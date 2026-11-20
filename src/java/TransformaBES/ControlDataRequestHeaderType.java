//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "ControlDataRequestHeaderType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"version", "businessCode", "messageUUID", "additionalProperty", "requestDate", "sendBy", "ipClient", "ipServer", "user", "besCbsRequestHeader", "besCrmRequestHeader"}
)
public class ControlDataRequestHeaderType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String version;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String businessCode;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String messageUUID;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected List<BesAdditionalPropertyType> additionalProperty;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    @XmlSchemaType(
        name = "dateTime"
    )
    protected XMLGregorianCalendar requestDate;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String sendBy;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String ipClient;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String ipServer;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String user;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected BesCbsRequestHeaderType besCbsRequestHeader;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected BesCrmRequestHeaderType besCrmRequestHeader;

    public ControlDataRequestHeaderType() {
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String value) {
        this.version = value;
    }

    public String getBusinessCode() {
        return this.businessCode;
    }

    public void setBusinessCode(String value) {
        this.businessCode = value;
    }

    public String getMessageUUID() {
        return this.messageUUID;
    }

    public void setMessageUUID(String value) {
        this.messageUUID = value;
    }

    public List<BesAdditionalPropertyType> getAdditionalProperty() {
        if (this.additionalProperty == null) {
            this.additionalProperty = new ArrayList();
        }

        return this.additionalProperty;
    }

    public XMLGregorianCalendar getRequestDate() {
        return this.requestDate;
    }

    public void setRequestDate(XMLGregorianCalendar value) {
        this.requestDate = value;
    }

    public String getSendBy() {
        return this.sendBy;
    }

    public void setSendBy(String value) {
        this.sendBy = value;
    }

    public String getIpClient() {
        return this.ipClient;
    }

    public void setIpClient(String value) {
        this.ipClient = value;
    }

    public String getIpServer() {
        return this.ipServer;
    }

    public void setIpServer(String value) {
        this.ipServer = value;
    }

    public String getUser() {
        return this.user;
    }

    public void setUser(String value) {
        this.user = value;
    }

    public BesCbsRequestHeaderType getBesCbsRequestHeader() {
        return this.besCbsRequestHeader;
    }

    public void setBesCbsRequestHeader(BesCbsRequestHeaderType value) {
        this.besCbsRequestHeader = value;
    }

    public BesCrmRequestHeaderType getBesCrmRequestHeader() {
        return this.besCrmRequestHeader;
    }

    public void setBesCrmRequestHeader(BesCrmRequestHeaderType value) {
        this.besCrmRequestHeader = value;
    }
}
