//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "AccessCodeResType",
    propOrder = {"accessCodeType", "accessOwnerId"}
)
public class AccessCodeResType {
    @XmlElement(
        required = true
    )
    protected String accessCodeType;
    @XmlElement(
        required = true
    )
    protected BigDecimal accessOwnerId;

    public AccessCodeResType() {
    }

    public String getAccessCodeType() {
        return this.accessCodeType;
    }

    public void setAccessCodeType(String value) {
        this.accessCodeType = value;
    }

    public BigDecimal getAccessOwnerId() {
        return this.accessOwnerId;
    }

    public void setAccessOwnerId(BigDecimal value) {
        this.accessOwnerId = value;
    }
}
