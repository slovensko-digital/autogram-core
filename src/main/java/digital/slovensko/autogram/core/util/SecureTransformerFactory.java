package digital.slovensko.autogram.core.util;

import net.sf.saxon.TransformerFactoryImpl;
import net.sf.saxon.lib.Feature;
import net.sf.saxon.trans.XPathException;

import javax.xml.XMLConstants;
import javax.xml.transform.TransformerConfigurationException;

/**
 * Transformer factory with the settings used across the application. JAXP creates it by its class name, so it has to
 * stay public with a public no-argument constructor.
 */
public class SecureTransformerFactory extends TransformerFactoryImpl {
    public SecureTransformerFactory() throws TransformerConfigurationException {
        super(new SecureSaxonConfiguration());
        setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, "");

        var configuration = getConfiguration();
        configuration.setConfigurationProperty(Feature.ALLOWED_PROTOCOLS, "#none");
        configuration.setConfigurationProperty(Feature.ALLOW_EXTERNAL_FUNCTIONS, false);
        configuration.setConfigurationProperty(Feature.DISABLE_XSL_EVALUATE, true);
        configuration.setCollectionFinder((context, collectionURI) -> {
            throw new XPathException("Access to collection " + collectionURI + " is not allowed", "FODC0002");
        });
    }
}
