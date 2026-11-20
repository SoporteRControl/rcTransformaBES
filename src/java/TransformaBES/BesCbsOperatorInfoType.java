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
    name = "BesCbsOperatorInfoType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"operatorID", "channelID"}
)
public class BesCbsOperatorInfoType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String operatorID;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String channelID;

    public BesCbsOperatorInfoType() {
    }

    public String getOperatorID() {
        return this.operatorID;
    }

    public void setOperatorID(String value) {
        this.operatorID = value;
    }

    public String getChannelID() {
        return this.channelID;
    }

    public void setChannelID(String value) {
        this.channelID = value;
    }
}
