//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "QueryMonitoringTTRespType",
    propOrder = {"monitoringTTlist"}
)
public class QueryMonitoringTTRespType {
    protected List<MonitoringTTListType> monitoringTTlist;

    public QueryMonitoringTTRespType() {
    }

    public List<MonitoringTTListType> getMonitoringTTlist() {
        if (this.monitoringTTlist == null) {
            this.monitoringTTlist = new ArrayList();
        }

        return this.monitoringTTlist;
    }
}
