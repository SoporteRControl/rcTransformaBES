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
    name = "QueryTTDetailRespType",
    propOrder = {"servReqSerialNo", "customerName", "customerType", "customerCategory", "custSubCategory", "customerLevel", "priority", "accessNumber", "acctNumber", "additionalFaultyNbr", "troubleTitle", "troubleType", "faultLocation", "acceptStaffNo", "tenantId", "occurrenceDate", "deadline", "mobileNo", "contactNumber2", "ttDescription", "email", "accessoryInfo", "acceptTime", "expectFeedbackTime", "processState", "nodeName", "workItemDeadLineTime", "workItemId", "workItemHandlingrole", "workItemHandlingStaff", "workItemHandlingcomment", "workItemCompleteTime", "workOrder", "samsDialog", "affectedNetworkElement", "ci", "reason", "externalSystemCaseID", "handleNodeRole", "hanldeNodeStaff", "handleNodeComment", "handleNodeCreateTime", "handleNodeCompleteTime"}
)
public class QueryTTDetailRespType {
    protected String servReqSerialNo;
    protected String customerName;
    protected String customerType;
    protected String customerCategory;
    protected String custSubCategory;
    protected String customerLevel;
    protected String priority;
    protected String accessNumber;
    protected String acctNumber;
    protected String additionalFaultyNbr;
    protected String troubleTitle;
    @XmlElement(
        required = true
    )
    protected String troubleType;
    protected String faultLocation;
    protected String acceptStaffNo;
    protected String tenantId;
    protected String occurrenceDate;
    protected String deadline;
    protected String mobileNo;
    protected String contactNumber2;
    protected String ttDescription;
    protected String email;
    protected String accessoryInfo;
    protected String acceptTime;
    protected String expectFeedbackTime;
    protected String processState;
    protected String nodeName;
    protected String workItemDeadLineTime;
    protected String workItemId;
    protected String workItemHandlingrole;
    protected String workItemHandlingStaff;
    protected String workItemHandlingcomment;
    protected String workItemCompleteTime;
    protected String workOrder;
    @XmlElement(
        name = "sAMSDialog"
    )
    protected String samsDialog;
    protected String affectedNetworkElement;
    @XmlElement(
        name = "cI"
    )
    protected String ci;
    protected String reason;
    protected String externalSystemCaseID;
    protected String handleNodeRole;
    protected String hanldeNodeStaff;
    protected String handleNodeComment;
    protected String handleNodeCreateTime;
    protected String handleNodeCompleteTime;

    public QueryTTDetailRespType() {
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public void setCustomerName(String value) {
        this.customerName = value;
    }

    public String getCustomerType() {
        return this.customerType;
    }

    public void setCustomerType(String value) {
        this.customerType = value;
    }

    public String getCustomerCategory() {
        return this.customerCategory;
    }

    public void setCustomerCategory(String value) {
        this.customerCategory = value;
    }

    public String getCustSubCategory() {
        return this.custSubCategory;
    }

    public void setCustSubCategory(String value) {
        this.custSubCategory = value;
    }

    public String getCustomerLevel() {
        return this.customerLevel;
    }

    public void setCustomerLevel(String value) {
        this.customerLevel = value;
    }

    public String getPriority() {
        return this.priority;
    }

    public void setPriority(String value) {
        this.priority = value;
    }

    public String getAccessNumber() {
        return this.accessNumber;
    }

    public void setAccessNumber(String value) {
        this.accessNumber = value;
    }

    public String getAcctNumber() {
        return this.acctNumber;
    }

    public void setAcctNumber(String value) {
        this.acctNumber = value;
    }

    public String getAdditionalFaultyNbr() {
        return this.additionalFaultyNbr;
    }

    public void setAdditionalFaultyNbr(String value) {
        this.additionalFaultyNbr = value;
    }

    public String getTroubleTitle() {
        return this.troubleTitle;
    }

    public void setTroubleTitle(String value) {
        this.troubleTitle = value;
    }

    public String getTroubleType() {
        return this.troubleType;
    }

    public void setTroubleType(String value) {
        this.troubleType = value;
    }

    public String getFaultLocation() {
        return this.faultLocation;
    }

    public void setFaultLocation(String value) {
        this.faultLocation = value;
    }

    public String getAcceptStaffNo() {
        return this.acceptStaffNo;
    }

    public void setAcceptStaffNo(String value) {
        this.acceptStaffNo = value;
    }

    public String getTenantId() {
        return this.tenantId;
    }

    public void setTenantId(String value) {
        this.tenantId = value;
    }

    public String getOccurrenceDate() {
        return this.occurrenceDate;
    }

    public void setOccurrenceDate(String value) {
        this.occurrenceDate = value;
    }

    public String getDeadline() {
        return this.deadline;
    }

    public void setDeadline(String value) {
        this.deadline = value;
    }

    public String getMobileNo() {
        return this.mobileNo;
    }

    public void setMobileNo(String value) {
        this.mobileNo = value;
    }

    public String getContactNumber2() {
        return this.contactNumber2;
    }

    public void setContactNumber2(String value) {
        this.contactNumber2 = value;
    }

    public String getTtDescription() {
        return this.ttDescription;
    }

    public void setTtDescription(String value) {
        this.ttDescription = value;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String value) {
        this.email = value;
    }

    public String getAccessoryInfo() {
        return this.accessoryInfo;
    }

    public void setAccessoryInfo(String value) {
        this.accessoryInfo = value;
    }

    public String getAcceptTime() {
        return this.acceptTime;
    }

    public void setAcceptTime(String value) {
        this.acceptTime = value;
    }

    public String getExpectFeedbackTime() {
        return this.expectFeedbackTime;
    }

    public void setExpectFeedbackTime(String value) {
        this.expectFeedbackTime = value;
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

    public String getWorkItemDeadLineTime() {
        return this.workItemDeadLineTime;
    }

    public void setWorkItemDeadLineTime(String value) {
        this.workItemDeadLineTime = value;
    }

    public String getWorkItemId() {
        return this.workItemId;
    }

    public void setWorkItemId(String value) {
        this.workItemId = value;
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

    public String getWorkItemCompleteTime() {
        return this.workItemCompleteTime;
    }

    public void setWorkItemCompleteTime(String value) {
        this.workItemCompleteTime = value;
    }

    public String getWorkOrder() {
        return this.workOrder;
    }

    public void setWorkOrder(String value) {
        this.workOrder = value;
    }

    public String getSAMSDialog() {
        return this.samsDialog;
    }

    public void setSAMSDialog(String value) {
        this.samsDialog = value;
    }

    public String getAffectedNetworkElement() {
        return this.affectedNetworkElement;
    }

    public void setAffectedNetworkElement(String value) {
        this.affectedNetworkElement = value;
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

    public String getExternalSystemCaseID() {
        return this.externalSystemCaseID;
    }

    public void setExternalSystemCaseID(String value) {
        this.externalSystemCaseID = value;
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
