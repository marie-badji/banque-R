package com.groupeisi.m2gl.endpoint;

import com.groupeisi.m2gl.service.BankSequestreService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import service.banksequestre.*;

@Endpoint
public class BankSequestreEndpoint {

    private static final String NAMESPACE = "http://www.service/banksequestre";

    private final BankSequestreService service;

    public BankSequestreEndpoint(BankSequestreService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "VerifyBankAccountRequest")
    @ResponsePayload
    public VerifyBankAccountResponse verify(@RequestPayload VerifyBankAccountRequest req) {
        VerifyBankAccountResponse res = new VerifyBankAccountResponse();
        res.setValid(service.verifyBankAccount(req.getAccountNumber()));
        return res;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "DebitBankAccountRequest")
    @ResponsePayload
    public DebitBankAccountResponse debit(@RequestPayload DebitBankAccountRequest req) {
        DebitBankAccountResponse res = new DebitBankAccountResponse();
        res.setSuccess(service.debitBankAccount(req.getAccountNumber(), req.getAmount()));
        return res;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "CreditBankAccountRequest")
    @ResponsePayload
    public CreditBankAccountResponse credit(@RequestPayload CreditBankAccountRequest req) {
        service.creditBankAccount(req.getAccountNumber(), req.getAmount());
        CreditBankAccountResponse res = new CreditBankAccountResponse();
        res.setSuccess(true);
        return res;
    }

    // --- Nouveau endpoint pour lier un wallet ---
    @PayloadRoot(namespace = NAMESPACE, localPart = "LinkBankToWalletRequest")
    @ResponsePayload
    public LinkBankToWalletResponse linkBankToWallet(@RequestPayload LinkBankToWalletRequest req) {
        LinkBankToWalletResponse res = new LinkBankToWalletResponse();
        boolean success = service.linkBankToWallet(req.getAccountNumber(), req.getWalletId());
        res.setSuccess(success);
        return res;
    }
}
