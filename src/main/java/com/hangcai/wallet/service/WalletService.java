package com.hangcai.wallet.service;

import java.util.Map;

public interface WalletService {

    Map<String, Object> getOverview(String userId);
}
