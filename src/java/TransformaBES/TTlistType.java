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
    name = "TTlistType",
    propOrder = {"ci", "reason", "troubleType", "processState", "nodeName", "troubleTitle", "ttDescription", "workItemHandlingrole", "workItemHandlingStaff", "workItemHandlingcomment", "servReqSerialNo", "acceptTime", "accessCodeRes", "handleNodeRole", "hanldeNodeStaff", "handleNodeComment", "handleNodeCreateTime", "handleNodeCompleteTime"}
)
public class TTlistType {
    @XmlElement(
        name = "cI"
    )
    protected String ci;
    protected String reason;
    @XmlElement(
        required = true
    )
    protected String troubleType;
    protected String processState;
    protected String nodeName;
    protected String troubleTitle;
    protected String ttDescription;
    protected String workItemHandlingrole;
    protected String workItemHandlingStaff;
    protected String workItemHandlingcomment;
    @XmlElement(
        required = true
    )
    protected String servReqSerialNo;
    protected String acceptTime;
    protected AccessCodeResType accessCodeRes;
    protected String handleNodeRole;
    protected String hanldeNodeStaff;
    protected String handleNodeComment;
    protected String handleNodeCreateTime;
    protected String handleNodeCompleteTime;

    public TTlistType() {
    }

    public String getCI() {
        return this.ci;
    }

    public void setCI(String value) {
        this.ci = value;
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String value) {
        this.reason = value;
    }

    public String getTroubleType() {
        return this.troubleType;
    }

    public void setTroubleType(String value) {
        this.troubleType = value;
    }

    public String getProcessState() {
        return this.processState;
    }

    public void setProcessState(String value) {
        this.processState = value;
    }

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String value) {
        this.nodeName = value;
    }

    public String getTroubleTitle() {
        return this.troubleTitle;
    }

    public void setTroubleTitle(String value) {
        this.troubleTitle = value;
    }

    public String getTtDescription() {
        return this.ttDescription;
    }

    public void setTtDescription(String value) {
        this.ttDescription = value;
    }

    public String getWorkItemHandlingrole() {
        return this.workItemHandlingrole;
    }

    public void setWorkItemHandlingrole(String value) {
        this.workItemHandlingrole = value;
    }

    public String getWorkItemHandlingStaff() {
        return this.workItemHandlingStaff;
    }

    public void setWorkItemHandlingStaff(String value) {
        this.workItemHandlingStaff = value;
    }

    public String getWorkItemHandlingcomment() {
        return this.workItemHandlingcomment;
    }

    public void setWorkItemHandlingcomment(String value) {
        this.workItemHandlingcomment = value;
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }

    public String getAcceptTime() {
        return this.acceptTime;
    }

    public void setAcceptTime(String value) {
        this.acceptTime = value;
    }

    public AccessCodeResType getAccessCodeRes() {
        return this.accessCodeRes;
    }

    public void setAccessCodeRes(AccessCodeResType value) {
        this.accessCodeRes = value;
    }

    public String getHandleNodeRole() {
        return this.handleNodeRole;
    }

    public void setHandleNodeRole(String value) {
        this.handleNodeRole = value;
    }

    public String getHanldeNodeStaff() {
        return this.hanldeNodeStaff;
    }

    public void setHanldeNodeStaff(String value) {
        this.hanldeNodeStaff = value;
    }

    public String getHandleNodeComment() {
        return this.handleNodeComment;
    }

    public void setHandleNodeComment(String value) {
        this.handleNodeComment = value;
    }

    public String getHandleNodeCreateTime() {
        return this.handleNodeCreateTime;
    }

    public void setHandleNodeCreateTime(String value) {
        this.handleNodeCreateTime = value;
    }

    public String getHandleNodeCompleteTime() {
        return this.handleNodeCompleteTime;
    }

    public void setHandleNodeCompleteTime(String value) {
        this.handleNodeCompleteTime = value;
    }
}
