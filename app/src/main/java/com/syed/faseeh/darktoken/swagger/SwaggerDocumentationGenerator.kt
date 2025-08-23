package com.syed.faseeh.darktoken.swagger

import android.content.Context
import android.util.Log
import com.syed.faseeh.darktoken.api.CoinMarketCapAPI
import com.syed.faseeh.darktoken.config.SwaggerConfig
import io.swagger.v3.core.util.Json
import io.swagger.v3.core.util.Yaml
import io.swagger.v3.jaxrs2.integration.JaxrsOpenApiContextBuilder
import io.swagger.v3.oas.integration.OpenApiConfigurationException
import io.swagger.v3.oas.integration.SwaggerConfiguration
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.servers.Server
import java.io.File
import java.io.FileWriter
import java.io.IOException

/**
 * Utility class to generate and manage Swagger documentation for the CryptoTracker app
 */
class SwaggerDocumentationGenerator {

    companion object {
        private const val TAG = "SwaggerDocGenerator"
        private const val SWAGGER_JSON_FILENAME = "swagger.json"
        private const val SWAGGER_YAML_FILENAME = "swagger.yaml"

        /**
         * Generate OpenAPI documentation for the CryptoTracker app
         */
        fun generateDocumentation(context: Context): OpenAPI {
            return OpenAPI().apply {
                info = Info().apply {
                    title = "CryptoTracker API Documentation"
                    description = "API documentation for cryptocurrency data used in CryptoTracker Android app. " +
                            "This app consumes CoinMarketCap API v1 endpoints for real-time cryptocurrency data."
                    version = "1.0.0"
                }
                
                servers = listOf(
                    Server().apply {
                        url = SwaggerConfig.API_BASE_URL
                        description = "CoinMarketCap API v1"
                    }
                )
            }
        }

        /**
         * Save Swagger documentation to JSON file in app's internal storage
         */
        fun saveDocumentationToFile(context: Context, openAPI: OpenAPI): Boolean {
            return try {
                val jsonString = Json.pretty(openAPI)
                
                // Save to internal storage
                val file = File(context.filesDir, SWAGGER_JSON_FILENAME)
                FileWriter(file).use { writer ->
                    writer.write(jsonString)
                }
                
                Log.i(TAG, "Swagger JSON documentation saved to: ${file.absolutePath}")
                true
            } catch (e: IOException) {
                Log.e(TAG, "Error saving Swagger JSON documentation", e)
                false
            }
        }

        /**
         * Save Swagger documentation to YAML file in app's internal storage
         */
        fun saveDocumentationToYamlFile(context: Context, openAPI: OpenAPI): Boolean {
            return try {
                val yamlString = Yaml.pretty(openAPI)
                
                // Save to internal storage
                val file = File(context.filesDir, SWAGGER_YAML_FILENAME)
                FileWriter(file).use { writer ->
                    writer.write(yamlString)
                }
                
                Log.i(TAG, "Swagger YAML documentation saved to: ${file.absolutePath}")
                true
            } catch (e: IOException) {
                Log.e(TAG, "Error saving Swagger YAML documentation", e)
                false
            }
        }

        /**
         * Save Swagger documentation in both JSON and YAML formats
         */
        fun saveDocumentationToBothFormats(context: Context, openAPI: OpenAPI): Pair<Boolean, Boolean> {
            val jsonSaved = saveDocumentationToFile(context, openAPI)
            val yamlSaved = saveDocumentationToYamlFile(context, openAPI)
            
            Log.i(TAG, "Documentation saved - JSON: $jsonSaved, YAML: $yamlSaved")
            return Pair(jsonSaved, yamlSaved)
        }

        /**
         * Get the file path where Swagger JSON documentation is stored
         */
        fun getDocumentationFilePath(context: Context): String {
            return File(context.filesDir, SWAGGER_JSON_FILENAME).absolutePath
        }

        /**
         * Get the file path where Swagger YAML documentation is stored
         */
        fun getYamlDocumentationFilePath(context: Context): String {
            return File(context.filesDir, SWAGGER_YAML_FILENAME).absolutePath
        }

        /**
         * Get both JSON and YAML documentation file paths
         */
        fun getBothDocumentationFilePaths(context: Context): Pair<String, String> {
            val jsonPath = getDocumentationFilePath(context)
            val yamlPath = getYamlDocumentationFilePath(context)
            return Pair(jsonPath, yamlPath)
        }

        /**
         * Log API endpoints documentation to console
         */
        fun logAPIEndpoints() {
            Log.i(TAG, "=== CryptoTracker API Endpoints ===")
            Log.i(TAG, "Base URL: ${CoinMarketCapAPI.BASE_URL}")
            Log.i(TAG, "")
            Log.i(TAG, "GET /ticker/ - Get all cryptocurrencies")
            Log.i(TAG, "  Parameters:")
            Log.i(TAG, "    - convert: Currency code (default: INR)")
            Log.i(TAG, "    - limit: Number of results (default: 10, max: 100)")
            Log.i(TAG, "    - start: Starting index for pagination")
            Log.i(TAG, "")
            Log.i(TAG, "Example calls used in app:")
            Log.i(TAG, "  - ${CoinMarketCapAPI.BASE_URL}/ticker/?convert=INR&limit=10")
            Log.i(TAG, "  - ${CoinMarketCapAPI.BASE_URL}/ticker/?convert=INR&start=10&limit=10")
            Log.i(TAG, "=====================================")
        }

        /**
         * Generate API documentation summary
         */
        fun getAPISummary(): String {
            return """
                CryptoTracker API Documentation Summary
                =====================================
                
                This Android app consumes the CoinMarketCap API v1 to display cryptocurrency data.
                
                Base URL: ${CoinMarketCapAPI.BASE_URL}
                
                Endpoints Used:
                1. GET /ticker/ - Retrieve cryptocurrency listings
                   - Supports pagination with 'start' parameter
                   - Limits results with 'limit' parameter (max 100)
                   - Converts prices with 'convert' parameter (app uses INR)
                
                Response Format:
                - JSON array of cryptocurrency objects
                - Each object contains: id, name, symbol, prices, and percentage changes
                
                Rate Limiting:
                - CoinMarketCap API has rate limits
                - App implements proper error handling for rate limit responses
                
                Data Usage:
                - App loads 10 cryptocurrencies initially
                - Supports infinite scroll loading additional batches of 10
                - Maximum limit enforced by app: ${com.syed.faseeh.darktoken.Common.Common.MAX_COIN_LOAD}
            """.trimIndent()
        }
    }
}
