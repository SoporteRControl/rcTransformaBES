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
    name = "BesCbsTimeFormatType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"timeType", "timeZoneID"}
)
public class BesCbsTimeFormatType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String timeType;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String timeZoneID;

    public BesCbsTimeFormatType() {
    }

    public String getTimeType() {
        return this.timeType;
    }

    public void setTimeType(String value) {
        this.timeType = value;
    }

    public String getTimeZoneID() {
        return this.timeZoneID;
    }

    public void setTimeZoneID(String value) {
        this.timeZoneID = value;
    }
}
