package proxy.client;

import java.util.List;

public class ClientWS {
    public static void main(String[] args) {
        EbankServer middleware = new Ebank().getEbankServerPort();
        System.out.println(middleware.convertEuroToDH(1000));
        BancAccount bancAccount = middleware.getAcoont(1);
        System.out.println(bancAccount.getAccountId());
        System.out.println(bancAccount.getBalance());
        System.out.println(bancAccount.getCreatedAt());
        List<BancAccount> accounts = middleware.accountList();
        accounts.forEach(acc-> {
            System.out.println("--------------------");
            System.out.println(acc.getAccountId());
            System.out.println(acc.getBalance());
            System.out.println(acc.getCreatedAt());
        });
    }
}
