package com.syed.faseeh.darktoken.api

import com.syed.faseeh.darktoken.Model.CoinModel
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.ArraySchema
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag

/**
 * CoinMarketCap API Interface Documentation
 * This interface documents the API endpoints used by the CryptoTracker app
 * Note: This is for documentation purposes only, actual API calls are made using OkHttp
 */
@Tag(name = "CoinMarketCap API", description = "Cryptocurrency market data API endpoints")
interface CoinMarketCapAPI {

    @Operation(
        summary = "Get cryptocurrency listings",
        description = "Retrieve a list of cryptocurrencies with their current market data including prices, market cap, and percentage changes"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Successful operation",
                content = [Content(
                    mediaType = "application/json",
                    array = ArraySchema(schema = Schema(implementation = CoinModel::class))
                )]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Bad request - Invalid parameters"
            ),
            ApiResponse(
                responseCode = "429",
                description = "Rate limit exceeded"
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error"
            )
        ]
    )
    fun getCryptocurrencyListings(
        @Parameter(
            description = "Currency to convert prices to",
            example = "INR",
            required = false
        )
        convert: String = "INR",

        @Parameter(
            description = "Number of results to return (1-100)",
            example = "10",
            required = false
        )
        limit: Int = 10,

        @Parameter(
            description = "Starting index for pagination",
            example = "0",
            required = false
        )
        start: Int = 0
    ): List<CoinModel>

    @Operation(
        summary = "Get specific cryptocurrency data",
        description = "Retrieve market data for a specific cryptocurrency by ID"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Successful operation",
                content = [Content(
                    mediaType = "application/json",
                    array = ArraySchema(schema = Schema(implementation = CoinModel::class))
                )]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Bad request - Invalid cryptocurrency ID"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Cryptocurrency not found"
            )
        ]
    )
    fun getCryptocurrencyById(
        @Parameter(
            description = "Cryptocurrency ID",
            example = "bitcoin",
            required = true
        )
        id: String,

        @Parameter(
            description = "Currency to convert prices to",
            example = "INR",
            required = false
        )
        convert: String = "INR"
    ): List<CoinModel>

    companion object {
        // API Endpoints used in the app
        const val BASE_URL = "https://api.coinmarketcap.com/v1"
        const val TICKER_ENDPOINT = "/ticker/"
        
        // Example API calls made by the app:
        // GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&limit=10
        // GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&start=10&limit=10
    }
}
