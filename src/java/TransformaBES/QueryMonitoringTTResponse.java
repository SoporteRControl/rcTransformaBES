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
    name = "QueryMonitoringTTResponse",
    propOrder = {"controlData", "detailResponse", "queryMonitoringTTResponse"}
)
public class QueryMonitoringTTResponse {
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
    protected QueryMonitoringTTRespType queryMonitoringTTResponse;

    public QueryMonitoringTTResponse() {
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

    public QueryMonitoringTTRespType getQueryMonitoringTTResponse() {
        return this.queryMonitoringTTResponse;
    }

    public void setQueryMonitoringTTResponse(QueryMonitoringTTRespType value) {
        this.queryMonitoringTTResponse = value;
    }
}
