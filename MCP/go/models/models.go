package models

import (
	"context"
	"github.com/mark3labs/mcp-go/mcp"
)

type Tool struct {
	Definition mcp.Tool
	Handler    func(ctx context.Context, req mcp.CallToolRequest) (*mcp.CallToolResult, error)
}

// CoinModel represents the CoinModel schema from the OpenAPI specification
type CoinModel struct {
	Price_usd string `json:"price_usd,omitempty"` // Current price in US Dollars
	Symbol string `json:"symbol"` // Symbol/ticker of the cryptocurrency
	Id string `json:"id"` // Unique identifier for the cryptocurrency
	Name string `json:"name"` // Full name of the cryptocurrency
	Percent_change_1h string `json:"percent_change_1h,omitempty"` // Percentage change in the last hour (can be negative)
	Percent_change_24h string `json:"percent_change_24h,omitempty"` // Percentage change in the last 24 hours (can be negative)
	Percent_change_7d string `json:"percent_change_7d,omitempty"` // Percentage change in the last 7 days (can be negative)
	Price_inr string `json:"price_inr,omitempty"` // Current price in Indian Rupees (when convert=INR is specified)
}

// ErrorResponse represents the ErrorResponse schema from the OpenAPI specification
type ErrorResponse struct {
	Details string `json:"details,omitempty"` // Additional error details (optional)
	ErrorField string `json:"error"` // Human-readable error message
	Status int `json:"status"` // HTTP status code
}

// PaginationInfo represents the PaginationInfo schema from the OpenAPI specification
type PaginationInfo struct {
	Total_items int `json:"total_items,omitempty"` // Total number of cryptocurrencies available
	Current_page int `json:"current_page,omitempty"` // Current page number (1-based)
	Has_next_page bool `json:"has_next_page,omitempty"` // Whether there are more pages available
	Items_per_page int `json:"items_per_page,omitempty"` // Number of items per page
}
