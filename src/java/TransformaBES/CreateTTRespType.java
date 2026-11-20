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
    name = "CreateTTRespType",
    propOrder = {"servReqSerialNo"}
)
public class CreateTTRespType {
    @XmlElement(
        required = true
    )
    protected String servReqSerialNo;

    public CreateTTRespType() {
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }
}
