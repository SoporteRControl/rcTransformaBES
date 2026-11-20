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
    name = "CreateTTResponse",
    propOrder = {"controlData", "detailResponse", "createTTResponse"}
)
public class CreateTTResponse {
    @XmlElement(
        required = true
    )
    protected ControlDataResponseHeaderType controlData;
    @XmlElement(
        required = true
    )
    protected DetailResponseType detailResponse;
    @XmlElement(
        required = true
    )
    protected CreateTTRespType createTTResponse;

    public CreateTTResponse() {
    }

    public ControlDataResponseHeaderType getControlData() {
        return this.controlData;
    }

    public void setControlData(ControlDataResponseHeaderType value) {
        this.controlData = value;
    }

    public DetailResponseType getDetailResponse() {
        return this.detailResponse;
    }

    public void setDetailResponse(DetailResponseType value) {
        this.detailResponse = value;
    }

    public CreateTTRespType getCreateTTResponse() {
        return this.createTTResponse;
    }

    public void setCreateTTResponse(CreateTTRespType value) {
        this.createTTResponse = value;
    }
}
