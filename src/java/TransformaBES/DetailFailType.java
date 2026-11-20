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
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "DetailFailType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"operationName", "errors"}
)
public class DetailFailType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected String operationName;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected List<ErrorType> errors;

    public DetailFailType() {
    }

    public String getOperationName() {
        return this.operationName;
    }

    public void setOperationName(String value) {
        this.operationName = value;
    }

    public List<ErrorType> getErrors() {
        if (this.errors == null) {
            this.errors = new ArrayList();
        }

        return this.errors;
    }
}
