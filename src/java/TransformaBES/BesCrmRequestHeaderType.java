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
    name = "BesCrmRequestHeaderType",
    namespace = "http://amx.com/mexico/telcel/esb/v1_2",
    propOrder = {"beId", "regionId", "operatorInfo", "channelType"}
)
public class BesCrmRequestHeaderType {
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected BigDecimal beId;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected BigDecimal regionId;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2"
    )
    protected BesCrmOperatorInfoType operatorInfo;
    @XmlElement(
        namespace = "http://amx.com/mexico/telcel/esb/v1_2",
        required = true
    )
    protected String channelType;

    public BesCrmRequestHeaderType() {
    }

    public BigDecimal getBeId() {
        return this.beId;
    }

    public void setBeId(BigDecimal value) {
        this.beId = value;
    }

    public BigDecimal getRegionId() {
        return this.regionId;
    }

    public void setRegionId(BigDecimal value) {
        this.regionId = value;
    }

    public BesCrmOperatorInfoType getOperatorInfo() {
        return this.operatorInfo;
    }

    public void setOperatorInfo(BesCrmOperatorInfoType value) {
        this.operatorInfo = value;
    }

    public String getChannelType() {
        return this.channelType;
    }

    public void setChannelType(String value) {
        this.channelType = value;
    }
}
