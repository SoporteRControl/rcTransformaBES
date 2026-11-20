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
    name = "UpdateTT",
    propOrder = {"controlData", "updateTT"}
)
public class UpdateTT {
    @XmlElement(
        required = true
    )
    protected ControlDataRequestHeaderType controlData;
    @XmlElement(
        required = true
    )
    protected UpdateTTPetType updateTT;

    public UpdateTT() {
    }

    public ControlDataRequestHeaderType getControlData() {
        return this.controlData;
    }

    public void setControlData(ControlDataRequestHeaderType value) {
        this.controlData = value;
    }

    public UpdateTTPetType getUpdateTT() {
        return this.updateTT;
    }

    public void setUpdateTT(UpdateTTPetType value) {
        this.updateTT = value;
    }
}
