package proxy.client;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the proxy.client package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ConvertEuroToDH_QNAME = new QName("http://ws/", "ConvertEuroToDH");
    private static final QName _ConvertEuroToDHResponse_QNAME = new QName("http://ws/", "ConvertEuroToDHResponse");
    private static final QName _AccountList_QNAME = new QName("http://ws/", "accountList");
    private static final QName _AccountListResponse_QNAME = new QName("http://ws/", "accountListResponse");
    private static final QName _GetAcoont_QNAME = new QName("http://ws/", "getAcoont");
    private static final QName _GetAcoontResponse_QNAME = new QName("http://ws/", "getAcoontResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: proxy.client
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConvertEuroToDH }
     * 
     * @return
     *     the new instance of {@link ConvertEuroToDH }
     */
    public ConvertEuroToDH createConvertEuroToDH() {
        return new ConvertEuroToDH();
    }

    /**
     * Create an instance of {@link ConvertEuroToDHResponse }
     * 
     * @return
     *     the new instance of {@link ConvertEuroToDHResponse }
     */
    public ConvertEuroToDHResponse createConvertEuroToDHResponse() {
        return new ConvertEuroToDHResponse();
    }

    /**
     * Create an instance of {@link AccountList }
     * 
     * @return
     *     the new instance of {@link AccountList }
     */
    public AccountList createAccountList() {
        return new AccountList();
    }

    /**
     * Create an instance of {@link AccountListResponse }
     * 
     * @return
     *     the new instance of {@link AccountListResponse }
     */
    public AccountListResponse createAccountListResponse() {
        return new AccountListResponse();
    }

    /**
     * Create an instance of {@link GetAcoont }
     * 
     * @return
     *     the new instance of {@link GetAcoont }
     */
    public GetAcoont createGetAcoont() {
        return new GetAcoont();
    }

    /**
     * Create an instance of {@link GetAcoontResponse }
     * 
     * @return
     *     the new instance of {@link GetAcoontResponse }
     */
    public GetAcoontResponse createGetAcoontResponse() {
        return new GetAcoontResponse();
    }

    /**
     * Create an instance of {@link BancAccount }
     * 
     * @return
     *     the new instance of {@link BancAccount }
     */
    public BancAccount createBancAccount() {
        return new BancAccount();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDH }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDH }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ConvertEuroToDH")
    public JAXBElement<ConvertEuroToDH> createConvertEuroToDH(ConvertEuroToDH value) {
        return new JAXBElement<>(_ConvertEuroToDH_QNAME, ConvertEuroToDH.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDHResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDHResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ConvertEuroToDHResponse")
    public JAXBElement<ConvertEuroToDHResponse> createConvertEuroToDHResponse(ConvertEuroToDHResponse value) {
        return new JAXBElement<>(_ConvertEuroToDHResponse_QNAME, ConvertEuroToDHResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccountList }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AccountList }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "accountList")
    public JAXBElement<AccountList> createAccountList(AccountList value) {
        return new JAXBElement<>(_AccountList_QNAME, AccountList.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccountListResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AccountListResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "accountListResponse")
    public JAXBElement<AccountListResponse> createAccountListResponse(AccountListResponse value) {
        return new JAXBElement<>(_AccountListResponse_QNAME, AccountListResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAcoont }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAcoont }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAcoont")
    public JAXBElement<GetAcoont> createGetAcoont(GetAcoont value) {
        return new JAXBElement<>(_GetAcoont_QNAME, GetAcoont.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAcoontResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAcoontResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAcoontResponse")
    public JAXBElement<GetAcoontResponse> createGetAcoontResponse(GetAcoontResponse value) {
        return new JAXBElement<>(_GetAcoontResponse_QNAME, GetAcoontResponse.class, null, value);
    }

}
