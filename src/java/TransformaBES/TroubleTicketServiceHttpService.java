//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceException;
import javax.xml.ws.WebServiceFeature;

@WebServiceClient(
    name = "TroubleTicketServiceHttpService",
    targetNamespace = "http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice",
    wsdlLocation = "http://iib.telcel.com:1730/mexico/telcel/di/sds/bes/tt/troubleticketservice/v1?wsdl"
)
public class TroubleTicketServiceHttpService extends Service {
    private static final URL TROUBLETICKETSERVICEHTTPSERVICE_WSDL_LOCATION;
    private static final WebServiceException TROUBLETICKETSERVICEHTTPSERVICE_EXCEPTION;
    private static final QName TROUBLETICKETSERVICEHTTPSERVICE_QNAME = new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "TroubleTicketServiceHttpService");

    public TroubleTicketServiceHttpService() {
        super(__getWsdlLocation(), TROUBLETICKETSERVICEHTTPSERVICE_QNAME);
    }

    public TroubleTicketServiceHttpService(WebServiceFeature... features) {
        super(__getWsdlLocation(), TROUBLETICKETSERVICEHTTPSERVICE_QNAME, features);
    }

    public TroubleTicketServiceHttpService(URL wsdlLocation) {
        super(wsdlLocation, TROUBLETICKETSERVICEHTTPSERVICE_QNAME);
    }

    public TroubleTicketServiceHttpService(URL wsdlLocation, WebServiceFeature... features) {
        super(wsdlLocation, TROUBLETICKETSERVICEHTTPSERVICE_QNAME, features);
    }

    public TroubleTicketServiceHttpService(URL wsdlLocation, QName serviceName) {
        super(wsdlLocation, serviceName);
    }

    public TroubleTicketServiceHttpService(URL wsdlLocation, QName serviceName, WebServiceFeature... features) {
        super(wsdlLocation, serviceName, features);
    }

    @WebEndpoint(
        name = "TroubleTicketServiceHttpPort"
    )
    public TroubleTicketService getTroubleTicketServiceHttpPort() {
        return (TroubleTicketService)super.getPort(new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "TroubleTicketServiceHttpPort"), TroubleTicketService.class);
    }

    @WebEndpoint(
        name = "TroubleTicketServiceHttpPort"
    )
    public TroubleTicketService getTroubleTicketServiceHttpPort(WebServiceFeature... features) {
        return (TroubleTicketService)super.getPort(new QName("http://www.amx.com.mx/mexico/telcel/di/sds/bes/tt/esb/troubleticketservice", "TroubleTicketServiceHttpPort"), TroubleTicketService.class, features);
    }

    private static URL __getWsdlLocation() {
        if (TROUBLETICKETSERVICEHTTPSERVICE_EXCEPTION != null) {
            throw TROUBLETICKETSERVICEHTTPSERVICE_EXCEPTION;
        } else {
            return TROUBLETICKETSERVICEHTTPSERVICE_WSDL_LOCATION;
        }
    }

    static {
        URL url = null;
        WebServiceException e = null;

        try {
            url = new URL("http://iib.telcel.com:1730/mexico/telcel/di/sds/bes/tt/troubleticketservice/v1?wsdl");
        } catch (MalformedURLException var3) {
            e = new WebServiceException(var3);
        }

        TROUBLETICKETSERVICEHTTPSERVICE_WSDL_LOCATION = url;
        TROUBLETICKETSERVICEHTTPSERVICE_EXCEPTION = e;
    }
}
