//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import javax.xml.ws.WebFault;

@WebFault(
    name = "generalException",
    targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice"
)
public class GeneralException extends Exception {
    private TroubleTicketServiceException faultInfo;

    public GeneralException(String message, TroubleTicketServiceException faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public GeneralException(String message, TroubleTicketServiceException faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public TroubleTicketServiceException getFaultInfo() {
        return this.faultInfo;
    }
}
