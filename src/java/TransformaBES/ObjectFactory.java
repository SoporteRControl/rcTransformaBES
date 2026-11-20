//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

@XmlRegistry
public class ObjectFactory {
    private static final QName _CreateTT_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "createTT");
    private static final QName _CreateTTResponse_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "createTTResponse");
    private static final QName _QueryTTList_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTList");
    private static final QName _QueryTTListResponse_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTListResponse");
    private static final QName _QueryTTDetail_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTDetail");
    private static final QName _QueryTTDetailResponse_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTDetailResponse");
    private static final QName _UpdateTT_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "updateTT");
    private static final QName _UpdateTTResponse_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "updateTTResponse");
    private static final QName _QueryMonitoringTT_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryMonitoringTT");
    private static final QName _QueryMonitoringTTResponse_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryMonitoringTTResponse");
    private static final QName _QueryTTOperations_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTOperations");
    private static final QName _QueryTTOperationsResponse_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTOperationsResponse");
    private static final QName _GeneralException_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "generalException");
    private static final QName _CreateTTPeticion_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "createTTPeticion");
    private static final QName _QueryTTListPeticion_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTListPeticion");
    private static final QName _QueryTTDetailPeticion_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTDetailPeticion");
    private static final QName _UpdateTTPeticion_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "updateTTPeticion");
    private static final QName _QueryMonitoringTTPeticion_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryMonitoringTTPeticion");
    private static final QName _QueryTTOperationsPeticion_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "queryTTOperationsPeticion");

    public ObjectFactory() {
    }

    public CreateTT createCreateTT() {
        return new CreateTT();
    }

    public CreateTTResponse createCreateTTResponse() {
        return new CreateTTResponse();
    }

    public QueryTTList createQueryTTList() {
        return new QueryTTList();
    }

    public QueryTTListResponse createQueryTTListResponse() {
        return new QueryTTListResponse();
    }

    public QueryTTDetail createQueryTTDetail() {
        return new QueryTTDetail();
    }

    public QueryTTDetailResponse createQueryTTDetailResponse() {
        return new QueryTTDetailResponse();
    }

    public UpdateTT createUpdateTT() {
        return new UpdateTT();
    }

    public UpdateTTResponse createUpdateTTResponse() {
        return new UpdateTTResponse();
    }

    public QueryMonitoringTT createQueryMonitoringTT() {
        return new QueryMonitoringTT();
    }

    public QueryMonitoringTTResponse createQueryMonitoringTTResponse() {
        return new QueryMonitoringTTResponse();
    }

    public QueryTTOperations createQueryTTOperations() {
        return new QueryTTOperations();
    }

    public QueryTTOperationsResponse createQueryTTOperationsResponse() {
        return new QueryTTOperationsResponse();
    }

    public TroubleTicketServiceException createTroubleTicketServiceException() {
        return new TroubleTicketServiceException();
    }

    public CreateTTPetType createCreateTTPetType() {
        return new CreateTTPetType();
    }

    public QueryTTListPetType createQueryTTListPetType() {
        return new QueryTTListPetType();
    }

    public QueryTTDetailPetType createQueryTTDetailPetType() {
        return new QueryTTDetailPetType();
    }

    public UpdateTTPetType createUpdateTTPetType() {
        return new UpdateTTPetType();
    }

    public QueryMonitoringTTPetType createQueryMonitoringTTPetType() {
        return new QueryMonitoringTTPetType();
    }

    public QueryTTOperationsPetType createQueryTTOperationsPetType() {
        return new QueryTTOperationsPetType();
    }

    public TTlistType createTTlistType() {
        return new TTlistType();
    }

    public AccessCodeResType createAccessCodeResType() {
        return new AccessCodeResType();
    }

    public MonitoringTTListType createMonitoringTTListType() {
        return new MonitoringTTListType();
    }

    public TTOperationsListType createTTOperationsListType() {
        return new TTOperationsListType();
    }

    public CreateTTRespType createCreateTTRespType() {
        return new CreateTTRespType();
    }

    public QueryTTListRespType createQueryTTListRespType() {
        return new QueryTTListRespType();
    }

    public QueryTTDetailRespType createQueryTTDetailRespType() {
        return new QueryTTDetailRespType();
    }

    public UpdateTTRespType createUpdateTTRespType() {
        return new UpdateTTRespType();
    }

    public QueryMonitoringTTRespType createQueryMonitoringTTRespType() {
        return new QueryMonitoringTTRespType();
    }

    public QueryTTOperationsRespType createQueryTTOperationsRespType() {
        return new QueryTTOperationsRespType();
    }

    public ControlDataRequestHeaderType createControlDataRequestHeaderType() {
        return new ControlDataRequestHeaderType();
    }

    public ControlDataResponseHeaderType createControlDataResponseHeaderType() {
        return new ControlDataResponseHeaderType();
    }

    public DetailResponseType createDetailResponseType() {
        return new DetailResponseType();
    }

    public ErrorType createErrorType() {
        return new ErrorType();
    }

    public DetailFailType createDetailFailType() {
        return new DetailFailType();
    }

    public BesAdditionalPropertyType createBesAdditionalPropertyType() {
        return new BesAdditionalPropertyType();
    }

    public BesCbsRequestHeaderType createBesCbsRequestHeaderType() {
        return new BesCbsRequestHeaderType();
    }

    public BesCrmRequestHeaderType createBesCrmRequestHeaderType() {
        return new BesCrmRequestHeaderType();
    }

    public BesCbsOperatorInfoType createBesCbsOperatorInfoType() {
        return new BesCbsOperatorInfoType();
    }

    public BesCbsOwnershipInfoType createBesCbsOwnershipInfoType() {
        return new BesCbsOwnershipInfoType();
    }

    public BesCrmOperatorInfoType createBesCrmOperatorInfoType() {
        return new BesCrmOperatorInfoType();
    }

    public PropertyErrorType createPropertyErrorType() {
        return new PropertyErrorType();
    }

    public BesCbsTimeFormatType createBesCbsTimeFormatType() {
        return new BesCbsTimeFormatType();
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "createTT"
    )
    public JAXBElement<CreateTT> createCreateTT(CreateTT value) {
        return new JAXBElement(_CreateTT_QNAME, CreateTT.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "createTTResponse"
    )
    public JAXBElement<CreateTTResponse> createCreateTTResponse(CreateTTResponse value) {
        return new JAXBElement(_CreateTTResponse_QNAME, CreateTTResponse.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTList"
    )
    public JAXBElement<QueryTTList> createQueryTTList(QueryTTList value) {
        return new JAXBElement(_QueryTTList_QNAME, QueryTTList.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTListResponse"
    )
    public JAXBElement<QueryTTListResponse> createQueryTTListResponse(QueryTTListResponse value) {
        return new JAXBElement(_QueryTTListResponse_QNAME, QueryTTListResponse.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTDetail"
    )
    public JAXBElement<QueryTTDetail> createQueryTTDetail(QueryTTDetail value) {
        return new JAXBElement(_QueryTTDetail_QNAME, QueryTTDetail.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTDetailResponse"
    )
    public JAXBElement<QueryTTDetailResponse> createQueryTTDetailResponse(QueryTTDetailResponse value) {
        return new JAXBElement(_QueryTTDetailResponse_QNAME, QueryTTDetailResponse.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "updateTT"
    )
    public JAXBElement<UpdateTT> createUpdateTT(UpdateTT value) {
        return new JAXBElement(_UpdateTT_QNAME, UpdateTT.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "updateTTResponse"
    )
    public JAXBElement<UpdateTTResponse> createUpdateTTResponse(UpdateTTResponse value) {
        return new JAXBElement(_UpdateTTResponse_QNAME, UpdateTTResponse.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryMonitoringTT"
    )
    public JAXBElement<QueryMonitoringTT> createQueryMonitoringTT(QueryMonitoringTT value) {
        return new JAXBElement(_QueryMonitoringTT_QNAME, QueryMonitoringTT.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryMonitoringTTResponse"
    )
    public JAXBElement<QueryMonitoringTTResponse> createQueryMonitoringTTResponse(QueryMonitoringTTResponse value) {
        return new JAXBElement(_QueryMonitoringTTResponse_QNAME, QueryMonitoringTTResponse.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTOperations"
    )
    public JAXBElement<QueryTTOperations> createQueryTTOperations(QueryTTOperations value) {
        return new JAXBElement(_QueryTTOperations_QNAME, QueryTTOperations.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTOperationsResponse"
    )
    public JAXBElement<QueryTTOperationsResponse> createQueryTTOperationsResponse(QueryTTOperationsResponse value) {
        return new JAXBElement(_QueryTTOperationsResponse_QNAME, QueryTTOperationsResponse.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "generalException"
    )
    public JAXBElement<TroubleTicketServiceException> createGeneralException(TroubleTicketServiceException value) {
        return new JAXBElement(_GeneralException_QNAME, TroubleTicketServiceException.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "createTTPeticion"
    )
    public JAXBElement<CreateTTPetType> createCreateTTPeticion(CreateTTPetType value) {
        return new JAXBElement(_CreateTTPeticion_QNAME, CreateTTPetType.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTListPeticion"
    )
    public JAXBElement<QueryTTListPetType> createQueryTTListPeticion(QueryTTListPetType value) {
        return new JAXBElement(_QueryTTListPeticion_QNAME, QueryTTListPetType.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTDetailPeticion"
    )
    public JAXBElement<QueryTTDetailPetType> createQueryTTDetailPeticion(QueryTTDetailPetType value) {
        return new JAXBElement(_QueryTTDetailPeticion_QNAME, QueryTTDetailPetType.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "updateTTPeticion"
    )
    public JAXBElement<UpdateTTPetType> createUpdateTTPeticion(UpdateTTPetType value) {
        return new JAXBElement(_UpdateTTPeticion_QNAME, UpdateTTPetType.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryMonitoringTTPeticion"
    )
    public JAXBElement<QueryMonitoringTTPetType> createQueryMonitoringTTPeticion(QueryMonitoringTTPetType value) {
        return new JAXBElement(_QueryMonitoringTTPeticion_QNAME, QueryMonitoringTTPetType.class, (Class)null, value);
    }

    @XmlElementDecl(
        namespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        name = "queryTTOperationsPeticion"
    )
    public JAXBElement<QueryTTOperationsPetType> createQueryTTOperationsPeticion(QueryTTOperationsPetType value) {
        return new JAXBElement(_QueryTTOperationsPeticion_QNAME, QueryTTOperationsPetType.class, (Class)null, value);
    }
}
