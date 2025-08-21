# Swagger API Documentation for CryptoTracker

This document explains the Swagger/OpenAPI documentation integration in the CryptoTracker Android application.

## Overview

CryptoTracker is an Android application that displays real-time cryptocurrency data from the CoinMarketCap API. This project now includes comprehensive Swagger/OpenAPI documentation for the API endpoints used by the application.

## Swagger Integration Components

### 1. Dependencies Added

The following Swagger dependencies have been added to `app/build.gradle`:

```gradle
// Swagger dependencies
implementation 'io.swagger.core.v3:swagger-core:2.2.8'
implementation 'io.swagger.core.v3:swagger-annotations:2.2.8'
implementation 'io.swagger.core.v3:swagger-models:2.2.8'
implementation 'io.swagger:swagger-codegen-cli:3.0.41'
implementation 'io.swagger.core.v3:swagger-jaxrs2:2.2.8'
```

### 2. Documentation Structure

#### Model Documentation
- **CoinModel.kt**: Enhanced with `@Schema` annotations to document the cryptocurrency data structure
- Includes field descriptions and examples for all properties

#### API Documentation
- **CoinMarketCapAPI.kt**: Interface documenting the CoinMarketCap API endpoints
- Comprehensive `@Operation`, `@Parameter`, and `@ApiResponse` annotations
- Documents both successful responses and error cases

#### Configuration
- **SwaggerConfig.kt**: OpenAPI configuration with server information
- **SwaggerDocumentationGenerator.kt**: Utility class for generating and managing documentation

### 3. API Endpoints Documented

#### GET /ticker/ - Get Cryptocurrency Listings
- **URL**: `https://api.coinmarketcap.com/v1/ticker/`
- **Parameters**:
  - `convert` (optional): Currency to convert prices to (default: INR)
  - `limit` (optional): Number of results to return (default: 10, max: 100)
  - `start` (optional): Starting index for pagination (default: 0)

**Example calls used in the app:**
```
GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&limit=10
GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&start=10&limit=10
```

#### Response Format
```json
[
  {
    "id": "bitcoin",
    "name": "Bitcoin",
    "symbol": "BTC",
    "price_usd": "45000.50",
    "percent_change_1h": "1.23",
    "percent_change_24h": "-2.45",
    "percent_change_7d": "5.67",
    "price_inr": "3745000.75"
  }
]
```

### 4. Documentation Generation

The app automatically generates Swagger documentation on startup:

1. **Initialization**: `MainActivity.initializeSwaggerDocumentation()`
2. **File Generation**: Creates `swagger.json` in app's internal storage
3. **Console Logging**: Outputs API endpoint information to console

#### Accessing Generated Documentation

The generated documentation is saved to:
```
/data/data/com.syed.faseeh.darktoken/files/swagger.json
```

You can access this file using Android Studio's Device File Explorer or adb:
```bash
adb shell run-as com.syed.faseeh.darktoken cat files/swagger.json
```

### 5. Features Documented

#### Pagination Support
- Initial load: First 10 cryptocurrencies
- Infinite scroll: Loads additional batches of 10
- Maximum limit: 1000 cryptocurrencies (configurable in `Common.MAX_COIN_LOAD`)

#### Error Handling
- Network failure handling
- Rate limit response handling
- Invalid parameter responses

#### Currency Conversion
- Default conversion to Indian Rupees (INR)
- Supports other currencies through API parameter

### 6. Development Benefits

#### For Developers
- Clear API contract documentation
- Type-safe model definitions with examples
- Comprehensive error response documentation
- Easy understanding of data flow

#### For Integration
- OpenAPI-compliant documentation
- Can be imported into tools like Postman
- Supports code generation for other platforms
- Standard format for API documentation

### 7. Usage Examples

#### Viewing Documentation in Code
```kotlin
// Get API summary
val summary = SwaggerDocumentationGenerator.getAPISummary()
Log.i("API_Docs", summary)

// Get documentation file path
val docPath = SwaggerDocumentationGenerator.getDocumentationFilePath(context)
```

#### Console Output
When the app starts, you'll see console output like:
```
I/SwaggerInit: API documentation generated successfully
I/SwaggerInit: Documentation path: /data/data/com.syed.faseeh.darktoken/files/swagger.json
I/SwaggerDocGenerator: === CryptoTracker API Endpoints ===
I/SwaggerDocGenerator: Base URL: https://api.coinmarketcap.com/v1
I/SwaggerDocGenerator: GET /ticker/ - Get all cryptocurrencies
```

### 8. Future Enhancements

Potential improvements for the Swagger integration:

1. **Swagger UI Integration**: Embed Swagger UI in a WebView for in-app documentation
2. **API Testing**: Add functionality to test API endpoints from within the app
3. **Export Features**: Allow exporting documentation to external files
4. **Real-time Updates**: Update documentation based on actual API responses
5. **Error Documentation**: Enhanced error response documentation with real examples

### 9. Related Files

- `app/build.gradle` - Swagger dependencies
- `app/src/main/java/com/syed/faseeh/darktoken/Model/CoinModel.kt` - Annotated data model
- `app/src/main/java/com/syed/faseeh/darktoken/api/CoinMarketCapAPI.kt` - API interface documentation
- `app/src/main/java/com/syed/faseeh/darktoken/config/SwaggerConfig.kt` - Configuration
- `app/src/main/java/com/syed/faseeh/darktoken/swagger/SwaggerDocumentationGenerator.kt` - Documentation generator
- `app/src/main/java/com/syed/faseeh/darktoken/MainActivity.kt` - Documentation initialization

### 10. Testing the Integration

To verify the Swagger integration:

1. **Build and Run**: Build the project and run the app
2. **Check Logs**: Look for Swagger initialization messages in the console
3. **Verify File Generation**: Check if swagger.json is generated in app storage
4. **API Calls**: Ensure API calls still work correctly with the new annotations

The Swagger integration is designed to be non-intrusive and doesn't affect the app's functionality while providing comprehensive API documentation.
