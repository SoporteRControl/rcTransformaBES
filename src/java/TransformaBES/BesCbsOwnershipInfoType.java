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
    name = "BesCbsOwnershipInfoType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"beid", "brid"}
)
public class BesCbsOwnershipInfoType {
    @XmlElement(
        name = "BEID",
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String beid;
    @XmlElement(
        name = "BRID",
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String brid;

    public BesCbsOwnershipInfoType() {
    }

    public String getBEID() {
        return this.beid;
    }

    public void setBEID(String value) {
        this.beid = value;
    }

    public String getBRID() {
        return this.brid;
    }

    public void setBRID(String value) {
        this.brid = value;
    }
}
