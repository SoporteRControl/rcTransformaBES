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
    name = "QueryTTListResponse",
    propOrder = {"controlData", "detailResponse", "queryTTListResponse"}
)
public class QueryTTListResponse {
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
    protected QueryTTListRespType queryTTListResponse;

    public QueryTTListResponse() {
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

    public QueryTTListRespType getQueryTTListResponse() {
        return this.queryTTListResponse;
    }

    public void setQueryTTListResponse(QueryTTListRespType value) {
        this.queryTTListResponse = value;
    }
}
