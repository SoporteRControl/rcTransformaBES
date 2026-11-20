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
    name = "DetailResponseType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"code", "severityLevel", "description", "actor", "businessMeaning"}
)
public class DetailResponseType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String code;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected Integer severityLevel;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String description;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String actor;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String businessMeaning;

    public DetailResponseType() {
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String value) {
        this.code = value;
    }

    public Integer getSeverityLevel() {
        return this.severityLevel;
    }

    public void setSeverityLevel(Integer value) {
        this.severityLevel = value;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String value) {
        this.description = value;
    }

    public String getActor() {
        return this.actor;
    }

    public void setActor(String value) {
        this.actor = value;
    }

    public String getBusinessMeaning() {
        return this.businessMeaning;
    }

    public void setBusinessMeaning(String value) {
        this.businessMeaning = value;
    }
}
