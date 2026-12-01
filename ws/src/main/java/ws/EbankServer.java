package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName = "Ebank")
public class EbankServer {
    @WebMethod(operationName = "ConvertEuroToDH")
    public double convert(@WebParam(name = "Amount") double montant){
        return montant*11.4;
    }
    @WebMethod
    public BancAccount getAcoont(@WebParam(name = "id") int accountId){
        return new BancAccount(accountId,100+Math.random()*10000, new Date());
    }
    @WebMethod
    public List<BancAccount> accountList(){
        return List.of(
                new BancAccount(1,100+Math.random()*10000, new Date()),
                new BancAccount(2,100+Math.random()*10000, new Date()),
                new BancAccount(3,100+Math.random()*10000, new Date())
        );
    }
}
