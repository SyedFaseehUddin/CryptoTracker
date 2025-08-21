package com.syed.faseeh.darktoken.Model

import io.swagger.v3.oas.annotations.media.Schema

/**
 * Created by HP on 3/12/2018.
 * CoinMarketCap API Response Model with Swagger annotations
 */
@Schema(description = "Cryptocurrency data model from CoinMarketCap API")
class CoinModel {
    
    @Schema(description = "Unique identifier for the cryptocurrency", example = "bitcoin")
    var id: String? = null
    
    @Schema(description = "Full name of the cryptocurrency", example = "Bitcoin")
    var name: String? = null
    
    @Schema(description = "Symbol/ticker of the cryptocurrency", example = "BTC")
    var symbol: String? = null
    
    @Schema(description = "Price in USD", example = "45000.50")
    var price_usd: String? = null
    
    @Schema(description = "Percentage change in the last hour", example = "1.23")
    var percent_change_1h: String? = null
    
    @Schema(description = "Percentage change in the last 24 hours", example = "-2.45")
    var percent_change_24h: String? = null
    
    @Schema(description = "Percentage change in the last 7 days", example = "5.67")
    var percent_change_7d: String? = null
    
    @Schema(description = "Price in Indian Rupees", example = "3745000.75")
    var price_inr: String? = null

    constructor()

    constructor(
        id: String, 
        name: String, 
        symbol: String, 
        price_usd: String, 
        percent_change_1h: String, 
        percent_change_24h: String, 
        percent_change_7d: String, 
        price_inr: String
    ) {
        this.id = id
        this.name = name
        this.symbol = symbol
        this.price_usd = price_usd
        this.percent_change_1h = percent_change_1h
        this.percent_change_24h = percent_change_24h
        this.percent_change_7d = percent_change_7d
        this.price_inr = price_inr
    }
}