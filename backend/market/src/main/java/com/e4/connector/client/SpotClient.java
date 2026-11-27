package com.e4.connector.client;

import com.e4.connector.client.impl.spot.BSwap;
import com.e4.connector.client.impl.spot.Blvt;
import com.e4.connector.client.impl.spot.C2C;
import com.e4.connector.client.impl.spot.Convert;
import com.e4.connector.client.impl.spot.CryptoLoans;
import com.e4.connector.client.impl.spot.Fiat;
import com.e4.connector.client.impl.spot.Futures;
import com.e4.connector.client.impl.spot.GiftCard;
import com.e4.connector.client.impl.spot.Margin;
import com.e4.connector.client.impl.spot.Market;
import com.e4.connector.client.impl.spot.Mining;
import com.e4.connector.client.impl.spot.NFT;
import com.e4.connector.client.impl.spot.Pay;
import com.e4.connector.client.impl.spot.PortfolioMargin;
import com.e4.connector.client.impl.spot.Rebate;
import com.e4.connector.client.impl.spot.Savings;
import com.e4.connector.client.impl.spot.Staking;
import com.e4.connector.client.impl.spot.SubAccount;
import com.e4.connector.client.impl.spot.Trade;
import com.e4.connector.client.impl.spot.UserData;
import com.e4.connector.client.impl.spot.Wallet;
import com.e4.connector.client.utils.ProxyAuth;


public interface SpotClient {
    void setShowLimitUsage(boolean showLimitUsage);
    void setProxy(ProxyAuth proxy);
    void unsetProxy();
    Blvt createBlvt();
    BSwap createBswap();
    C2C createC2C();
    Convert createConvert();
    CryptoLoans createCryptoLoans();
    Fiat createFiat();
    Futures createFutures();
    GiftCard createGiftCard();
    Market createMarket();
    Margin createMargin();
    Mining createMining();
    NFT createNFT();
    Pay createPay();
    PortfolioMargin createPortfolioMargin();
    Rebate createRebate();
    Savings createSavings();
    Staking createStaking();
    SubAccount createSubAccount();
    Trade createTrade();
    UserData createUserData();
    Wallet createWallet();
}
