package com.syed.faseeh.darktoken

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.util.Log
import android.widget.Adapter
import android.widget.Toast
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.syed.faseeh.darktoken.Adapter.CoinAdapter
import com.syed.faseeh.darktoken.Common.Common
import com.syed.faseeh.darktoken.Interface.ILoadMore
import com.syed.faseeh.darktoken.Model.CoinModel
import com.syed.faseeh.darktoken.swagger.SwaggerDocumentationGenerator
import kotlinx.android.synthetic.main.activity_main.*
import okhttp3.*
import java.io.IOException

/**
 * Main Activity for CryptoTracker App
 * 
 * This activity displays cryptocurrency data fetched from CoinMarketCap API v1.
 * API Documentation is available via Swagger annotations and configuration.
 * 
 * API Endpoints Used:
 * - GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&limit=10 (initial load)
 * - GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&start={index}&limit=10 (pagination)
 * 
 * Features:
 * - Displays top cryptocurrencies with real-time data
 * - Supports pull-to-refresh
 * - Infinite scroll pagination
 * - Currency conversion to INR
 * 
 * @see com.syed.faseeh.darktoken.api.CoinMarketCapAPI for API documentation
 * @see com.syed.faseeh.darktoken.Model.CoinModel for data model
 */
class MainActivity : AppCompatActivity(), ILoadMore {

    internal var items: MutableList<CoinModel> = ArrayList()
    internal lateinit var adapter: CoinAdapter
    internal lateinit var client: OkHttpClient
    internal lateinit var request: Request

    override fun onLoadMore() {
        if(items.size<= Common.MAX_COIN_LOAD)
            loadNext10coin(items.size)
        else
            Toast.makeText(this@MainActivity,"Data Max is "+Common.MAX_COIN_LOAD, Toast.LENGTH_SHORT).show()
    }

    /**
     * Load next batch of 10 cryptocurrencies for pagination
     * 
     * API Call: GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&start={index}&limit=10
     * 
     * @param index Starting index for pagination (0-based)
     * 
     * Query Parameters:
     * - convert=INR: Convert prices to Indian Rupees
     * - start={index}: Starting index for pagination
     * - limit=10: Number of results to return
     * 
     * Response: Array of CoinModel objects with cryptocurrency data
     * 
     * @see com.syed.faseeh.darktoken.api.CoinMarketCapAPI.getCryptocurrencyListings
     */
    private fun loadNext10coin(index: Int) {
        client = OkHttpClient()
        request = Request.Builder()
            .url(String.format("https://api.coinmarketcap.com/v1/ticker/?convert=INR&start=%d&limit=10", index))
            .build()

        swipe_to_refresh.isRefreshing = true
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call?, e: IOException?) {
                Log.d("API_Error", "Failed to load next 10 coins: ${e.toString()}")
            }

            override fun onResponse(call: Call?, response: Response) {
                val body = response.body()!!.string()
                val gson = Gson()
                val newItems = gson.fromJson<List<CoinModel>>(body, object : TypeToken<List<CoinModel>>() {}.type)
                
                runOnUiThread {
                    items.addAll(newItems)
                    adapter.setLoaded()
                    adapter.updateData(items)
                    swipe_to_refresh.isRefreshing = false
                    
                    Log.d("API_Success", "Loaded ${newItems.size} coins, total: ${items.size}")
                }
            }
        })
    }

    /**
     * Load initial batch of top 10 cryptocurrencies
     * 
     * API Call: GET https://api.coinmarketcap.com/v1/ticker/?convert=INR&limit=10
     * 
     * Query Parameters:
     * - convert=INR: Convert prices to Indian Rupees
     * - limit=10: Number of results to return (top 10 by market cap)
     * 
     * Response: Array of CoinModel objects with cryptocurrency data
     * Default sorting is by market cap rank (1-10 for top cryptocurrencies)
     * 
     * @see com.syed.faseeh.darktoken.api.CoinMarketCapAPI.getCryptocurrencyListings
     */
    private fun loadFirst10coin() {
        client = OkHttpClient()
        request = Request.Builder()
            .url("https://api.coinmarketcap.com/v1/ticker/?convert=INR&limit=10")
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call?, e: IOException?) {
                Log.d("API_Error", "Failed to load initial coins: ${e.toString()}")
            }

            override fun onResponse(call: Call?, response: Response) {
                val body = response.body()!!.string()
                val gson = Gson()
                items = gson.fromJson(body, object : TypeToken<List<CoinModel>>() {}.type)
                
                runOnUiThread {
                    adapter.updateData(items)
                    Log.d("API_Success", "Loaded initial ${items.size} coins")
                }
            }
        })
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Swagger documentation
        initializeSwaggerDocumentation()

        swipe_to_refresh.post { loadFirst10coin() }

        swipe_to_refresh.setOnRefreshListener {
            items.clear()
            loadFirst10coin()
            setupAdapter()
        }
        coin_recycler_view.layoutManager = LinearLayoutManager(this)
        setupAdapter()
    }

    /**
     * Initialize Swagger API documentation
     * Generates and saves API documentation for the CoinMarketCap endpoints used by this app
     * Creates both JSON and YAML formats for comprehensive documentation
     */
    private fun initializeSwaggerDocumentation() {
        try {
            // Generate OpenAPI documentation
            val openAPI = SwaggerDocumentationGenerator.generateDocumentation(this)
            
            // Save documentation to both JSON and YAML formats
            val (jsonSaved, yamlSaved) = SwaggerDocumentationGenerator.saveDocumentationToBothFormats(this, openAPI)
            
            if (jsonSaved || yamlSaved) {
                Log.i("SwaggerInit", "API documentation generated successfully")
                
                val (jsonPath, yamlPath) = SwaggerDocumentationGenerator.getBothDocumentationFilePaths(this)
                if (jsonSaved) {
                    Log.i("SwaggerInit", "JSON documentation: $jsonPath")
                }
                if (yamlSaved) {
                    Log.i("SwaggerInit", "YAML documentation: $yamlPath")
                }
            }
            
            // Log API endpoints for debugging
            SwaggerDocumentationGenerator.logAPIEndpoints()
            
        } catch (e: Exception) {
            Log.e("SwaggerInit", "Error initializing Swagger documentation", e)
        }
    }


    private fun setupAdapter(){
        adapter= CoinAdapter(coin_recycler_view,this@MainActivity,items)
        coin_recycler_view.adapter=adapter
        adapter.setLoadMore(this)
    }
}
