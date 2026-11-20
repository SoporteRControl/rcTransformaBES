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
    name = "BesCrmOperatorInfoType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"operatorCode", "orgId"}
)
public class BesCrmOperatorInfoType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String operatorCode;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected BigDecimal orgId;

    public BesCrmOperatorInfoType() {
    }

    public String getOperatorCode() {
        return this.operatorCode;
    }

    public void setOperatorCode(String value) {
        this.operatorCode = value;
    }

    public BigDecimal getOrgId() {
        return this.orgId;
    }

    public void setOrgId(BigDecimal value) {
        this.orgId = value;
    }
}
