//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "BesCbsRequestHeaderType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"ownershipInfo", "operatorInfo", "accessMode", "msgLanguageCode", "timeFormat"}
)
public class BesCbsRequestHeaderType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected BesCbsOwnershipInfoType ownershipInfo;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected BesCbsOperatorInfoType operatorInfo;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String accessMode;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String msgLanguageCode;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected BesCbsTimeFormatType timeFormat;

    public BesCbsRequestHeaderType() {
    }

    public BesCbsOwnershipInfoType getOwnershipInfo() {
        return this.ownershipInfo;
    }

    public void setOwnershipInfo(BesCbsOwnershipInfoType value) {
        this.ownershipInfo = value;
    }

    public BesCbsOperatorInfoType getOperatorInfo() {
        return this.operatorInfo;
    }

    public void setOperatorInfo(BesCbsOperatorInfoType value) {
        this.operatorInfo = value;
    }

    public String getAccessMode() {
        return this.accessMode;
    }

    public void setAccessMode(String value) {
        this.accessMode = value;
    }

    public String getMsgLanguageCode() {
        return this.msgLanguageCode;
    }

    public void setMsgLanguageCode(String value) {
        this.msgLanguageCode = value;
    }

    public BesCbsTimeFormatType getTimeFormat() {
        return this.timeFormat;
    }

    public void setTimeFormat(BesCbsTimeFormatType value) {
        this.timeFormat = value;
    }
}
