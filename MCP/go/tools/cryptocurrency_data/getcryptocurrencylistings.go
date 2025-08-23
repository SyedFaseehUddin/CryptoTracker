package tools

import (
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"strings"

	"github.com/cryptotracker-api-documentation/mcp-server/config"
	"github.com/cryptotracker-api-documentation/mcp-server/models"
	"github.com/mark3labs/mcp-go/mcp"
)

func GetcryptocurrencylistingsHandler(cfg *config.APIConfig) func(ctx context.Context, request mcp.CallToolRequest) (*mcp.CallToolResult, error) {
	return func(ctx context.Context, request mcp.CallToolRequest) (*mcp.CallToolResult, error) {
		args, ok := request.Params.Arguments.(map[string]any)
		if !ok {
			return mcp.NewToolResultError("Invalid arguments object"), nil
		}
		queryParams := make([]string, 0)
		if val, ok := args["convert"]; ok {
			queryParams = append(queryParams, fmt.Sprintf("convert=%v", val))
		}
		if val, ok := args["limit"]; ok {
			queryParams = append(queryParams, fmt.Sprintf("limit=%v", val))
		}
		if val, ok := args["start"]; ok {
			queryParams = append(queryParams, fmt.Sprintf("start=%v", val))
		}
		queryString := ""
		if len(queryParams) > 0 {
			queryString = "?" + strings.Join(queryParams, "&")
		}
		url := fmt.Sprintf("%s/ticker/%s", cfg.BaseURL, queryString)
		req, err := http.NewRequest("GET", url, nil)
		if err != nil {
			return mcp.NewToolResultErrorFromErr("Failed to create request", err), nil
		}
		// No authentication required for this endpoint
		req.Header.Set("Accept", "application/json")

		resp, err := http.DefaultClient.Do(req)
		if err != nil {
			return mcp.NewToolResultErrorFromErr("Request failed", err), nil
		}
		defer resp.Body.Close()

		body, err := io.ReadAll(resp.Body)
		if err != nil {
			return mcp.NewToolResultErrorFromErr("Failed to read response body", err), nil
		}

		if resp.StatusCode >= 400 {
			return mcp.NewToolResultError(fmt.Sprintf("API error: %s", body)), nil
		}
		// Use properly typed response
		var result []CoinModel
		if err := json.Unmarshal(body, &result); err != nil {
			// Fallback to raw text if unmarshaling fails
			return mcp.NewToolResultText(string(body)), nil
		}

		prettyJSON, err := json.MarshalIndent(result, "", "  ")
		if err != nil {
			return mcp.NewToolResultErrorFromErr("Failed to format JSON", err), nil
		}

		return mcp.NewToolResultText(string(prettyJSON)), nil
	}
}

func CreateGetcryptocurrencylistingsTool(cfg *config.APIConfig) models.Tool {
	tool := mcp.NewTool("get_ticker",
		mcp.WithDescription("Get cryptocurrency listings"),
		mcp.WithString("convert", mcp.Description("Currency to convert prices to. The app primarily uses INR (Indian Rupees).\nOther supported currencies include USD, EUR, BTC, etc.\n")),
		mcp.WithNumber("limit", mcp.Description("Number of results to return. Maximum value is 100.\nThe app typically loads 10 cryptocurrencies at a time.\n")),
		mcp.WithNumber("start", mcp.Description("Starting index for pagination (1-based). Used for infinite scroll loading.\nWhen loading the next batch, this should be set to the current number of loaded items + 1.\n")),
	)

	return models.Tool{
		Definition: tool,
		Handler:    GetcryptocurrencylistingsHandler(cfg),
	}
}
