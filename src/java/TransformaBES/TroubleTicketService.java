//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.WebParam.Mode;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.ws.Holder;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

@WebService(
    name = "TroubleTicketService",
    targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice"
)
@XmlSeeAlso({ObjectFactory.class})
public interface TroubleTicketService {
    @WebMethod(
        action = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice/createTT"
    )
    @RequestWrapper(
        localName = "createTT",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.CreateTT"
    )
    @ResponseWrapper(
        localName = "createTTResponse",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.CreateTTResponse"
    )
    void createTT(@WebParam(name = "controlData",targetNamespace = "") ControlDataRequestHeaderType var1, @WebParam(name = "createTT",targetNamespace = "") CreateTTPetType var2, @WebParam(name = "controlData",targetNamespace = "",mode = Mode.OUT) Holder<ControlDataResponseHeaderType> var3, @WebParam(name = "detailResponse",targetNamespace = "",mode = Mode.OUT) Holder<DetailResponseType> var4, @WebParam(name = "createTTResponse",targetNamespace = "",mode = Mode.OUT) Holder<CreateTTRespType> var5) throws GeneralException;

    @WebMethod(
        action = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice/queryTTList"
    )
    @RequestWrapper(
        localName = "queryTTList",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryTTList"
    )
    @ResponseWrapper(
        localName = "queryTTListResponse",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryTTListResponse"
    )
    void queryTTList(@WebParam(name = "controlData",targetNamespace = "") ControlDataRequestHeaderType var1, @WebParam(name = "queryTTList",targetNamespace = "") QueryTTListPetType var2, @WebParam(name = "controlData",targetNamespace = "",mode = Mode.OUT) Holder<ControlDataResponseHeaderType> var3, @WebParam(name = "detailResponse",targetNamespace = "",mode = Mode.OUT) Holder<DetailResponseType> var4, @WebParam(name = "queryTTListResponse",targetNamespace = "",mode = Mode.OUT) Holder<QueryTTListRespType> var5) throws GeneralException;

    @WebMethod(
        action = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice/queryTTDetail"
    )
    @RequestWrapper(
        localName = "queryTTDetail",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryTTDetail"
    )
    @ResponseWrapper(
        localName = "queryTTDetailResponse",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryTTDetailResponse"
    )
    void queryTTDetail(@WebParam(name = "controlData",targetNamespace = "") ControlDataRequestHeaderType var1, @WebParam(name = "queryTTDetail",targetNamespace = "") QueryTTDetailPetType var2, @WebParam(name = "controlData",targetNamespace = "",mode = Mode.OUT) Holder<ControlDataResponseHeaderType> var3, @WebParam(name = "detailResponse",targetNamespace = "",mode = Mode.OUT) Holder<DetailResponseType> var4, @WebParam(name = "queryTTDetailResponse",targetNamespace = "",mode = Mode.OUT) Holder<QueryTTDetailRespType> var5) throws GeneralException;

    @WebMethod(
        action = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice/updateTT"
    )
    @RequestWrapper(
        localName = "updateTT",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.UpdateTT"
    )
    @ResponseWrapper(
        localName = "updateTTResponse",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.UpdateTTResponse"
    )
    void updateTT(@WebParam(name = "controlData",targetNamespace = "") ControlDataRequestHeaderType var1, @WebParam(name = "updateTT",targetNamespace = "") UpdateTTPetType var2, @WebParam(name = "controlData",targetNamespace = "",mode = Mode.OUT) Holder<ControlDataResponseHeaderType> var3, @WebParam(name = "detailResponse",targetNamespace = "",mode = Mode.OUT) Holder<DetailResponseType> var4, @WebParam(name = "updateTTResponse",targetNamespace = "",mode = Mode.OUT) Holder<UpdateTTRespType> var5) throws GeneralException;

    @WebMethod(
        action = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice/queryMonitoringTT"
    )
    @RequestWrapper(
        localName = "queryMonitoringTT",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryMonitoringTT"
    )
    @ResponseWrapper(
        localName = "queryMonitoringTTResponse",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryMonitoringTTResponse"
    )
    void queryMonitoringTT(@WebParam(name = "controlData",targetNamespace = "") ControlDataRequestHeaderType var1, @WebParam(name = "queryMonitoringTT",targetNamespace = "") QueryMonitoringTTPetType var2, @WebParam(name = "controlData",targetNamespace = "",mode = Mode.OUT) Holder<ControlDataResponseHeaderType> var3, @WebParam(name = "detailResponse",targetNamespace = "",mode = Mode.OUT) Holder<DetailResponseType> var4, @WebParam(name = "queryMonitoringTTResponse",targetNamespace = "",mode = Mode.OUT) Holder<QueryMonitoringTTRespType> var5) throws GeneralException;

    @WebMethod(
        action = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice/queryTTOperations"
    )
    @RequestWrapper(
        localName = "queryTTOperations",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryTTOperations"
    )
    @ResponseWrapper(
        localName = "queryTTOperationsResponse",
        targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
        className = "TransformaBES.QueryTTOperationsResponse"
    )
    void queryTTOperations(@WebParam(name = "controlData",targetNamespace = "") ControlDataRequestHeaderType var1, @WebParam(name = "queryTTOperations",targetNamespace = "") QueryTTOperationsPetType var2, @WebParam(name = "controlData",targetNamespace = "",mode = Mode.OUT) Holder<ControlDataResponseHeaderType> var3, @WebParam(name = "detailResponse",targetNamespace = "",mode = Mode.OUT) Holder<DetailResponseType> var4, @WebParam(name = "queryTTOperationsResponse",targetNamespace = "",mode = Mode.OUT) Holder<QueryTTOperationsRespType> var5) throws GeneralException;
}
