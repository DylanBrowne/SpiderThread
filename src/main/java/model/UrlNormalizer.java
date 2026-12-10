
package model;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

public class UrlNormalizer {

    /**
     * Resolves a discovered URL against the current page URL,
     * validates its scheme, and normalizes its structure.
     *
     * @param theBaseUrl URL of the page containing the link
     * @param theDiscoveredUrl URL extracted from the HTML
     * @return normalized absolute URL, or null if invalid
     */
    public static String normalizeUrl(
            final String theBaseUrl,
            final String theDiscoveredUrl) {

        if (theBaseUrl == null || theDiscoveredUrl == null
                || theDiscoveredUrl.isBlank()) {
            return null;
        }

        try {
            URI baseUri = new URI(theBaseUrl);
            URI discoveredUri = new URI(theDiscoveredUrl.trim());

            URI resolvedUri = baseUri.resolve(discoveredUri).normalize();

            String scheme = resolvedUri.getScheme();

            if (scheme == null
                    || !(scheme.equalsIgnoreCase("http")
                    || scheme.equalsIgnoreCase("https"))) {
                return null;
            }

            if (resolvedUri.getHost() == null) {
                return null;
            }

            URI normalizedUri = new URI(
                    scheme.toLowerCase(Locale.ROOT),
                    resolvedUri.getUserInfo(),
                    resolvedUri.getHost().toLowerCase(Locale.ROOT),
                    resolvedUri.getPort(),
                    resolvedUri.getPath(),
                    resolvedUri.getQuery(),
                    null
            );

            return normalizedUri.toASCIIString();

        } catch (URISyntaxException | IllegalArgumentException ex) {
            return null;
        }
    }
}

