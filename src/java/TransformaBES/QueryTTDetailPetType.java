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
    name = "QueryTTDetailPetType",
    propOrder = {"servReqSerialNo", "externalSystem"}
)
public class QueryTTDetailPetType {
    @XmlElement(
        required = true
    )
    protected String servReqSerialNo;
    @XmlElement(
        required = true
    )
    protected String externalSystem;

    public QueryTTDetailPetType() {
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }

    public String getExternalSystem() {
        return this.externalSystem;
    }

    public void setExternalSystem(String value) {
        this.externalSystem = value;
    }
}
