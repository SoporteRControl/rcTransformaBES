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
    name = "ControlDataResponseHeaderType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"version", "resultCode", "resultDesc", "additionalProperty", "msgLanguageCode", "messageUUID", "responseDate", "sendBy", "latency"}
)
public class ControlDataResponseHeaderType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String version;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String resultCode;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String resultDesc;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected List<BesAdditionalPropertyType> additionalProperty;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String msgLanguageCode;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String messageUUID;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    @XmlSchemaType(
        name = "dateTime"
    )
    protected XMLGregorianCalendar responseDate;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String sendBy;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected int latency;

    public ControlDataResponseHeaderType() {
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String value) {
        this.version = value;
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(String value) {
        this.resultCode = value;
    }

    public String getResultDesc() {
        return this.resultDesc;
    }

    public void setResultDesc(String value) {
        this.resultDesc = value;
    }

    public List<BesAdditionalPropertyType> getAdditionalProperty() {
        if (this.additionalProperty == null) {
            this.additionalProperty = new ArrayList();
        }

        return this.additionalProperty;
    }

    public String getMsgLanguageCode() {
        return this.msgLanguageCode;
    }

    public void setMsgLanguageCode(String value) {
        this.msgLanguageCode = value;
    }

    public String getMessageUUID() {
        return this.messageUUID;
    }

    public void setMessageUUID(String value) {
        this.messageUUID = value;
    }

    public XMLGregorianCalendar getResponseDate() {
        return this.responseDate;
    }

    public void setResponseDate(XMLGregorianCalendar value) {
        this.responseDate = value;
    }

    public String getSendBy() {
        return this.sendBy;
    }

    public void setSendBy(String value) {
        this.sendBy = value;
    }

    public int getLatency() {
        return this.latency;
    }

    public void setLatency(int value) {
        this.latency = value;
    }
}
