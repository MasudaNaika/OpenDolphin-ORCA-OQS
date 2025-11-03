package open.dolphin.oqs.densho;

import java.io.ByteArrayOutputStream;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.TransformerException;
import org.apache.xml.security.c14n.Canonicalizer;
import org.w3c.dom.Node;

/**
 * PrescriptionXml.
 *
 * @author masuda, Masudana Ika
 */
public class PrescriptionXml {

    private static final String CR = "\n";
    private static final byte[] LINE_SEPARATOR = CR.getBytes(StandardCharsets.UTF_8);
    private static final String XML_NS = "http://www.w3.org/2000/xmlns/";
    private static final String XSI_NS = "http://www.w3.org/2001/XMLSchema-instance";
    private static final String XS_NS = "http://www.w3.org/2000/09/xmldsig#";
    private static final String XA_NS = "http://uri.etsi.org/01903/v1.3.2#";

    static {
        org.apache.xml.security.Init.init();
    }

    public String createInPrescriptionXml(String csv) throws Exception {

        // Create a new Document
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        dbFactory.setNamespaceAware(true);
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.newDocument();
        // Omitting the standalone attribute in xml declaration
        doc.setXmlStandalone(true);

        // Create root element
        Element rootElement = doc.createElement("Document");
        rootElement.setAttributeNS(XML_NS, "xmlns:xsi", XSI_NS);
        rootElement.setAttribute("id", "Document");
        rootElement.setAttributeNS(XSI_NS, "xsi:noNamespaceSchemaLocation", "EI.xsd");
        doc.appendChild(rootElement);

        // Create Prescription element
        Element prescription = doc.createElement("Prescription");
        rootElement.appendChild(prescription);

        // Create PrescriptionManagement element
        Element prescriptionManagement = doc.createElement("PrescriptionManagement");
        prescriptionManagement.setAttribute("id", "PrescriptionManagement");
        prescription.appendChild(prescriptionManagement);

        // Create Version element
        Element version = doc.createElement("Version");
        version.setAttribute("Value", "EPS1.0");
        prescriptionManagement.appendChild(version);

        // Create PrescriptionDocument element
        Element prescriptionDocument = doc.createElement("PrescriptionDocument");
        prescriptionDocument.setAttribute("id", "PrescriptionDocument");
        prescriptionDocument.setTextContent(getBase64(csv));
        prescription.appendChild(prescriptionDocument);

        String xml = dumpXml(doc, false);

        return xml;
    }
    
    public String createPrescriptionXml(String csv) throws Exception {

        // Create a new Document
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        dbFactory.setNamespaceAware(true);
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.newDocument();
        // Omitting the standalone attribute in xml declaration
        doc.setXmlStandalone(true);

        // Create root element
        Element rootElement = doc.createElement("Document");
        rootElement.setAttributeNS(XML_NS, "xmlns:xsi", XSI_NS);
        rootElement.setAttribute("id", "Document");
        rootElement.setAttributeNS(XSI_NS, "xsi:noNamespaceSchemaLocation", "EP.xsd");
        doc.appendChild(rootElement);

        // Create Prescription element
        Element prescription = doc.createElement("Prescription");
        rootElement.appendChild(prescription);

        // Create PrescriptionManagement element
        Element prescriptionManagement = doc.createElement("PrescriptionManagement");
        prescriptionManagement.setAttribute("id", "PrescriptionManagement");
        prescription.appendChild(prescriptionManagement);

        // Create Version element
        Element version = doc.createElement("Version");
        version.setAttribute("Value", "EPS1.0");
        prescriptionManagement.appendChild(version);

        // Create PrescriptionDocument element
        Element prescriptionDocument = doc.createElement("PrescriptionDocument");
        prescriptionDocument.setAttribute("id", "PrescriptionDocument");
        prescriptionDocument.setTextContent(getBase64(csv));
        prescription.appendChild(prescriptionDocument);

        String xml = dumpXml(doc, false);

        return xml;
    }

    public String createSignedPrescriptionXml(String uuid, String csv, HPKICardInfo cardInfo) throws Exception {

        // Create a new Document
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        dbFactory.setNamespaceAware(true);
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.newDocument();
        // Omitting the standalone attribute in xml declaration
        doc.setXmlStandalone(true);

        // Create root element
        Element rootElement = doc.createElement("Document");
        rootElement.setAttributeNS(XML_NS, "xmlns:xsi", XSI_NS);
        rootElement.setAttribute("id", "Document");
        rootElement.setAttributeNS(XSI_NS, "xsi:noNamespaceSchemaLocation", "EP.xsd");
        doc.appendChild(rootElement);

        // Create Prescription element
        Element prescription = doc.createElement("Prescription");
        rootElement.appendChild(prescription);

        // Create PrescriptionManagement element
        Element prescriptionManagement = doc.createElement("PrescriptionManagement");
        prescriptionManagement.setAttribute("id", "PrescriptionManagement");
        prescription.appendChild(prescriptionManagement);

        // Create Version element
        Element version = doc.createElement("Version");
        version.setAttribute("Value", "EPS1.0");
        prescriptionManagement.appendChild(version);

        // Create PrescriptionDocument element
        Element prescriptionDocument = doc.createElement("PrescriptionDocument");
        prescriptionDocument.setAttribute("id", "PrescriptionDocument");
        prescriptionDocument.setTextContent(getBase64(csv));
        prescription.appendChild(prescriptionDocument);

        // Create PrescriptionSign element
        Element prescriptionSign = doc.createElement("PrescriptionSign");
        prescription.appendChild(prescriptionSign);

        // Create Signature element
        Element signature = doc.createElementNS(XS_NS, "xs:Signature");
        signature.setAttributeNS(XML_NS, "xmlns:xs", XS_NS);
        signature.setAttribute("Id", "PrescriptionSign");
        prescriptionSign.appendChild(signature);

        // Create SignedInfo element
        Element signedInfo = doc.createElementNS(XS_NS, "xs:SignedInfo");
        signedInfo.setAttribute("Id", String.format("%s-SignedInfo", uuid));
        signature.appendChild(signedInfo);

        // Create CanonicalizationMethod element
        Element canonicalizationMethod = doc.createElementNS(XS_NS, "xs:CanonicalizationMethod");
        canonicalizationMethod.setAttribute("Algorithm", "http://www.w3.org/2001/10/xml-exc-c14n#");
        signedInfo.appendChild(canonicalizationMethod);

        // Create SignatureMethod element
        Element signatureMethod = doc.createElementNS(XS_NS, "xs:SignatureMethod");
        signatureMethod.setAttribute("Algorithm", "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256");
        signedInfo.appendChild(signatureMethod);

        // Create Reference1 element
        Element reference1 = doc.createElementNS(XS_NS, "xs:Reference");
        reference1.setAttribute("Id", String.format("%s-Reference-PrescriptionDocument", uuid));
        reference1.setAttribute("URI", "#PrescriptionDocument");
        signedInfo.appendChild(reference1);

        // Create Transforms element
        Element transforms1 = doc.createElementNS(XS_NS, "xs:Transforms");
        reference1.appendChild(transforms1);
        Element transform1 = doc.createElement("xs:Transform");
        transform1.setAttribute("Algorithm", "http://www.w3.org/2001/10/xml-exc-c14n#");
        transforms1.appendChild(transform1);

        // Create DigestMethod element for Reference1
        Element digestMethod1 = doc.createElementNS(XS_NS, "xs:DigestMethod");
        digestMethod1.setAttribute("Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        reference1.appendChild(digestMethod1);

        // Create DigestValue element for Reference1
        Element digestValue1 = doc.createElementNS(XS_NS, "xs:DigestValue");
        reference1.appendChild(digestValue1);

        // Create Reference2 element
        Element reference2 = doc.createElementNS(XS_NS, "xs:Reference");
        reference2.setAttribute("Id", String.format("%s-Reference-KeyInfo", uuid));
        reference2.setAttribute("URI", String.format("#%s-KeyInfo", uuid));
        signedInfo.appendChild(reference2);

        // Create Transforms element
        Element transforms2 = doc.createElementNS(XS_NS, "xs:Transforms");
        reference2.appendChild(transforms2);
        Element transform2 = doc.createElementNS(XS_NS, "xs:Transform");
        transform2.setAttribute("Algorithm", "http://www.w3.org/2001/10/xml-exc-c14n#");
        transforms2.appendChild(transform2);

        // Create DigestMethod element for Reference2
        Element digestMethod2 = doc.createElementNS(XS_NS, "xs:DigestMethod");
        digestMethod2.setAttribute("Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        reference2.appendChild(digestMethod2);

        // Create DigestValue element for Reference2
        Element digestValue2 = doc.createElementNS(XS_NS, "xs:DigestValue");
        reference2.appendChild(digestValue2);

        // Create Reference3 element
        Element reference3 = doc.createElementNS(XS_NS, "xs:Reference");
        reference3.setAttribute("Id", String.format("%s-Reference-SignedProperties", uuid));
        reference3.setAttribute("Type", "http://uri.etsi.org/01903#SignedProperties");
        reference3.setAttribute("URI", String.format("#%s-SignedProperties", uuid));
        signedInfo.appendChild(reference3);

        // Create Transforms element
        Element transforms3 = doc.createElementNS(XS_NS, "xs:Transforms");
        reference3.appendChild(transforms3);
        Element transform3 = doc.createElementNS(XS_NS, "xs:Transform");
        transform3.setAttribute("Algorithm", "http://www.w3.org/2001/10/xml-exc-c14n#");
        transforms3.appendChild(transform3);

        // Create DigestMethod element for Reference3
        Element digestMethod3 = doc.createElementNS(XS_NS, "xs:DigestMethod");
        digestMethod3.setAttribute("Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        reference3.appendChild(digestMethod3);

        // Create DigestValue element for Reference3
        Element digestValue3 = doc.createElementNS(XS_NS, "xs:DigestValue");
        reference3.appendChild(digestValue3);

        // Create SignatureValue element
        Element signatureValue = doc.createElementNS(XS_NS, "xs:SignatureValue");
        signatureValue.setAttribute("Id", String.format("%s-SignatureValue", uuid));
        signature.appendChild(signatureValue);

        // Create KeyInfo element
        Element keyInfo = doc.createElementNS(XS_NS, "xs:KeyInfo");
        keyInfo.setAttribute("Id", String.format("%s-KeyInfo", uuid));
        signature.appendChild(keyInfo);

        // Create X509Data element
        Element x509Data = doc.createElementNS(XS_NS, "xs:X509Data");
        keyInfo.appendChild(x509Data);

        // Create X509Certificate element
        Element x509Certificate = doc.createElementNS(XS_NS, "xs:X509Certificate");
        x509Certificate.setTextContent(getBase64(cardInfo.getX509certs(), false));    // + CR);
        x509Data.appendChild(x509Certificate);

        // Create Object element
        Element object = doc.createElementNS(XS_NS, "xs:Object");
        object.setAttributeNS(XML_NS, "xmlns:xa", XA_NS);
        signature.appendChild(object);

        // Create QualifyingProperties element
        Element qualifyingProperties = doc.createElementNS(XA_NS, "xa:QualifyingProperties");
        qualifyingProperties.setAttribute("Id", String.format("%s-QualifyingProperties", uuid));
        qualifyingProperties.setAttribute("Target", "#PrescriptionSign");
        object.appendChild(qualifyingProperties);

        // Create SignedProperties element
        Element signedProperties = doc.createElementNS(XA_NS, "xa:SignedProperties");
        signedProperties.setAttribute("Id", String.format("%s-SignedProperties", uuid));
        qualifyingProperties.appendChild(signedProperties);

        // Create SignedSignatureProperties element
        Element signedSignatureProperties = doc.createElementNS(XA_NS, "xa:SignedSignatureProperties");
        signedProperties.appendChild(signedSignatureProperties);

        // Create SigningCertificateV2 element
        Element signingCertificateV2 = doc.createElementNS(XA_NS, "xa:SigningCertificateV2");
        signedSignatureProperties.appendChild(signingCertificateV2);

        // Create Cert element
        Element cert = doc.createElementNS(XA_NS, "xa:Cert");
        signingCertificateV2.appendChild(cert);

        // Create CertDigest element
        Element certDigest = doc.createElementNS(XA_NS, "xa:CertDigest");
        cert.appendChild(certDigest);

        // Create DigestMethod element for CertDigest
        Element digestMethodCert = doc.createElementNS(XS_NS, "xs:DigestMethod");
        digestMethodCert.setAttribute("Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        certDigest.appendChild(digestMethodCert);

        // Create DigestValue element for CertDigest
        Element digestValueCert = doc.createElementNS(XS_NS, "xs:DigestValue");
        digestValueCert.setTextContent(getDigest(cardInfo.getX509certs(), false));    // + CR);
        certDigest.appendChild(digestValueCert);

        // set digest values
        digestValue1.setTextContent(getDigest(cannonicanize(prescriptionDocument, null), false));   // + CR);
        digestValue2.setTextContent(getDigest(cannonicanize(keyInfo, "xa"), false));    // + CR);
        digestValue3.setTextContent(getDigest(cannonicanize(signedProperties, "xa"), false));   // + CR);

        // set SignatureValue
        byte[] signedInfoXml = cannonicanize(signedInfo, "xs");
        byte[] signatureBytes = HPKICardReader.getHPKISignature(cardInfo, signedInfoXml);
        signatureValue.setTextContent(getBase64(signatureBytes, false)); // + CR);

        String xml = dumpXml(doc, false);

        return xml;

    }

    private String getDigest(byte[] bytes, boolean mime) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
        return getBase64(digest, mime);
    }

    private String getBase64(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        return Base64.getEncoder().encodeToString(bytes);
    }

    private String getBase64(byte[] bytes, boolean mime) {
        return mime
                ? Base64.getMimeEncoder(76, LINE_SEPARATOR).encodeToString(bytes)
                : Base64.getEncoder().encodeToString(bytes);
    }

    private String dumpXml(Node node, boolean omitDeclare) throws TransformerException {
        // XMLの生成
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "no");
        if (omitDeclare) {
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
        }
        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(node), new StreamResult(writer));
        return writer.toString();
    }

    private byte[] cannonicanize(Node node, String namespaces) throws Exception {

        // Canonicalizerのインスタンスを取得
        Canonicalizer canonicalizer = Canonicalizer.getInstance(Canonicalizer.ALGO_ID_C14N_EXCL_OMIT_COMMENTS);

        // XMLをCanonical XMLに変換
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        canonicalizer.canonicalizeSubtree(node, namespaces, baos);

        // 結果を出力
        return baos.toByteArray();
    }

}
