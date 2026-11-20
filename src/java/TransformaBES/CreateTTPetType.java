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
    name = "CreateTTPetType",
    propOrder = {"externalSystem", "customerName", "customerType", "accessNumber", "acctNumber", "troubleTitle", "troubleType", "faultLocation", "mobileNo", "ttDescription", "accessoryInfo", "acceptTime", "curp", "paymentChannel", "primaryOffering", "susbcriptionRegion", "contactNumber2", "activationDateofProduct", "problemProduct", "problemExampleDates", "billCycle", "coordinates", "street", "betweenStreets", "neighborhood", "municipality", "state", "region", "zipCode", "country", "internalFlag", "donorCarrier", "donorNumber", "donorRegion", "donorPlace", "recipientCarrier", "recipientNumber", "recipientRegion", "recipientPlace", "errorCode", "activationTransationId", "listenedRecording", "imei", "technology", "simVersion", "deviceSoftwareVersion", "model", "brand", "frequency", "acceptStaffNo", "duplicateFlag", "commonPhrases", "destinationnode", "destination", "exampleLines", "workOrder", "samsDialog", "affectedNetworkElement", "ci", "reason", "externalSystemCaseID"}
)
public class CreateTTPetType {
    @XmlElement(
        required = true
    )
    protected String externalSystem;
    protected String customerName;
    protected String customerType;
    @XmlElement(
        required = true
    )
    protected String accessNumber;
    @XmlElement(
        required = true
    )
    protected String acctNumber;
    @XmlElement(
        required = true
    )
    protected String troubleTitle;
    @XmlElement(
        required = true
    )
    protected String troubleType;
    protected String faultLocation;
    protected String mobileNo;
    @XmlElement(
        required = true
    )
    protected String ttDescription;
    protected String accessoryInfo;
    @XmlElement(
        required = true
    )
    protected String acceptTime;
    @XmlElement(
        name = "cURP"
    )
    protected String curp;
    protected String paymentChannel;
    protected String primaryOffering;
    protected String susbcriptionRegion;
    protected String contactNumber2;
    protected String activationDateofProduct;
    protected String problemProduct;
    protected String problemExampleDates;
    protected String billCycle;
    protected String coordinates;
    protected String street;
    protected String betweenStreets;
    protected String neighborhood;
    protected String municipality;
    protected String state;
    protected String region;
    protected String zipCode;
    protected String country;
    protected String internalFlag;
    protected String donorCarrier;
    protected String donorNumber;
    protected String donorRegion;
    protected String donorPlace;
    protected String recipientCarrier;
    protected String recipientNumber;
    protected String recipientRegion;
    protected String recipientPlace;
    protected String errorCode;
    protected String activationTransationId;
    protected String listenedRecording;
    @XmlElement(
        name = "iMEI"
    )
    protected String imei;
    protected String technology;
    @XmlElement(
        name = "sIMVersion"
    )
    protected String simVersion;
    protected String deviceSoftwareVersion;
    protected String model;
    protected String brand;
    protected String frequency;
    @XmlElement(
        required = true
    )
    protected String acceptStaffNo;
    protected String duplicateFlag;
    protected String commonPhrases;
    protected String destinationnode;
    protected String destination;
    protected String exampleLines;
    protected String workOrder;
    @XmlElement(
        name = "sAMSDialog"
    )
    protected String samsDialog;
    protected String affectedNetworkElement;
    @XmlElement(
        name = "cI",
        required = true
    )
    protected String ci;
    @XmlElement(
        required = true
    )
    protected String reason;
    @XmlElement(
        required = true
    )
    protected String externalSystemCaseID;

    public CreateTTPetType() {
    }

    public String getExternalSystem() {
        return this.externalSystem;
    }

    public void setExternalSystem(String value) {
        this.externalSystem = value;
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

    public String getMobileNo() {
        return this.mobileNo;
    }

    public void setMobileNo(String value) {
        this.mobileNo = value;
    }

    public String getTtDescription() {
        return this.ttDescription;
    }

    public void setTtDescription(String value) {
        this.ttDescription = value;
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

    public String getCURP() {
        return this.curp;
    }

    public void setCURP(String value) {
        this.curp = value;
    }

    public String getPaymentChannel() {
        return this.paymentChannel;
    }

    public void setPaymentChannel(String value) {
        this.paymentChannel = value;
    }

    public String getPrimaryOffering() {
        return this.primaryOffering;
    }

    public void setPrimaryOffering(String value) {
        this.primaryOffering = value;
    }

    public String getSusbcriptionRegion() {
        return this.susbcriptionRegion;
    }

    public void setSusbcriptionRegion(String value) {
        this.susbcriptionRegion = value;
    }

    public String getContactNumber2() {
        return this.contactNumber2;
    }

    public void setContactNumber2(String value) {
        this.contactNumber2 = value;
    }

    public String getActivationDateofProduct() {
        return this.activationDateofProduct;
    }

    public void setActivationDateofProduct(String value) {
        this.activationDateofProduct = value;
    }

    public String getProblemProduct() {
        return this.problemProduct;
    }

    public void setProblemProduct(String value) {
        this.problemProduct = value;
    }

    public String getProblemExampleDates() {
        return this.problemExampleDates;
    }

    public void setProblemExampleDates(String value) {
        this.problemExampleDates = value;
    }

    public String getBillCycle() {
        return this.billCycle;
    }

    public void setBillCycle(String value) {
        this.billCycle = value;
    }

    public String getCoordinates() {
        return this.coordinates;
    }

    public void setCoordinates(String value) {
        this.coordinates = value;
    }

    public String getStreet() {
        return this.street;
    }

    public void setStreet(String value) {
        this.street = value;
    }

    public String getBetweenStreets() {
        return this.betweenStreets;
    }

    public void setBetweenStreets(String value) {
        this.betweenStreets = value;
    }

    public String getNeighborhood() {
        return this.neighborhood;
    }

    public void setNeighborhood(String value) {
        this.neighborhood = value;
    }

    public String getMunicipality() {
        return this.municipality;
    }

    public void setMunicipality(String value) {
        this.municipality = value;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String value) {
        this.state = value;
    }

    public String getRegion() {
        return this.region;
    }

    public void setRegion(String value) {
        this.region = value;
    }

    public String getZipCode() {
        return this.zipCode;
    }

    public void setZipCode(String value) {
        this.zipCode = value;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String value) {
        this.country = value;
    }

    public String getInternalFlag() {
        return this.internalFlag;
    }

    public void setInternalFlag(String value) {
        this.internalFlag = value;
    }

    public String getDonorCarrier() {
        return this.donorCarrier;
    }

    public void setDonorCarrier(String value) {
        this.donorCarrier = value;
    }

    public String getDonorNumber() {
        return this.donorNumber;
    }

    public void setDonorNumber(String value) {
        this.donorNumber = value;
    }

    public String getDonorRegion() {
        return this.donorRegion;
    }

    public void setDonorRegion(String value) {
        this.donorRegion = value;
    }

    public String getDonorPlace() {
        return this.donorPlace;
    }

    public void setDonorPlace(String value) {
        this.donorPlace = value;
    }

    public String getRecipientCarrier() {
        return this.recipientCarrier;
    }

    public void setRecipientCarrier(String value) {
        this.recipientCarrier = value;
    }

    public String getRecipientNumber() {
        return this.recipientNumber;
    }

    public void setRecipientNumber(String value) {
        this.recipientNumber = value;
    }

    public String getRecipientRegion() {
        return this.recipientRegion;
    }

    public void setRecipientRegion(String value) {
        this.recipientRegion = value;
    }

    public String getRecipientPlace() {
        return this.recipientPlace;
    }

    public void setRecipientPlace(String value) {
        this.recipientPlace = value;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String value) {
        this.errorCode = value;
    }

    public String getActivationTransationId() {
        return this.activationTransationId;
    }

    public void setActivationTransationId(String value) {
        this.activationTransationId = value;
    }

    public String getListenedRecording() {
        return this.listenedRecording;
    }

    public void setListenedRecording(String value) {
        this.listenedRecording = value;
    }

    public String getIMEI() {
        return this.imei;
    }

    public void setIMEI(String value) {
        this.imei = value;
    }

    public String getTechnology() {
        return this.technology;
    }

    public void setTechnology(String value) {
        this.technology = value;
    }

    public String getSIMVersion() {
        return this.simVersion;
    }

    public void setSIMVersion(String value) {
        this.simVersion = value;
    }

    public String getDeviceSoftwareVersion() {
        return this.deviceSoftwareVersion;
    }

    public void setDeviceSoftwareVersion(String value) {
        this.deviceSoftwareVersion = value;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String value) {
        this.model = value;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String value) {
        this.brand = value;
    }

    public String getFrequency() {
        return this.frequency;
    }

    public void setFrequency(String value) {
        this.frequency = value;
    }

    public String getAcceptStaffNo() {
        return this.acceptStaffNo;
    }

    public void setAcceptStaffNo(String value) {
        this.acceptStaffNo = value;
    }

    public String getDuplicateFlag() {
        return this.duplicateFlag;
    }

    public void setDuplicateFlag(String value) {
        this.duplicateFlag = value;
    }

    public String getCommonPhrases() {
        return this.commonPhrases;
    }

    public void setCommonPhrases(String value) {
        this.commonPhrases = value;
    }

    public String getDestinationnode() {
        return this.destinationnode;
    }

    public void setDestinationnode(String value) {
        this.destinationnode = value;
    }

    public String getDestination() {
        return this.destination;
    }

    public void setDestination(String value) {
        this.destination = value;
    }

    public String getExampleLines() {
        return this.exampleLines;
    }

    public void setExampleLines(String value) {
        this.exampleLines = value;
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
}
