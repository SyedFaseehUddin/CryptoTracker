package com.syed.faseeh.darktoken.config

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.Contact
import io.swagger.v3.oas.annotations.info.Info
import io.swagger.v3.oas.annotations.info.License
import io.swagger.v3.oas.annotations.servers.Server

/**
 * Swagger/OpenAPI Configuration for CryptoTracker App
 * This documents the CoinMarketCap API endpoints used by the application
 */
@OpenAPIDefinition(
    info = Info(
        title = "CryptoTracker API Documentation",
        description = "API documentation for cryptocurrency data used in CryptoTracker Android app. " +
                "This app consumes CoinMarketCap API v1 endpoints.",
        version = "1.0.0",
        contact = Contact(
            name = "CryptoTracker Support",
            email = "support@cryptotracker.com"
        ),
        license = License(
            name = "MIT License",
            url = "https://opensource.org/licenses/MIT"
        )
    ),
    servers = [
        Server(
            description = "CoinMarketCap API v1",
            url = "https://api.coinmarketcap.com/v1"
        )
    ]
)
class SwaggerConfig {
    
    companion object {
        const val API_BASE_URL = "https://api.coinmarketcap.com/v1"
        const val TICKER_ENDPOINT = "/ticker/"
        
        // API Documentation constants
        const val DEFAULT_LIMIT = 10
        const val MAX_LIMIT = 100
        const val DEFAULT_CONVERT = "INR"
    }
}
