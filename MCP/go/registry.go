package main

import (
	"github.com/cryptotracker-api-documentation/mcp-server/config"
	"github.com/cryptotracker-api-documentation/mcp-server/models"
	tools_cryptocurrency_data "github.com/cryptotracker-api-documentation/mcp-server/tools/cryptocurrency_data"
)

func GetAll(cfg *config.APIConfig) []models.Tool {
	return []models.Tool{
		tools_cryptocurrency_data.CreateGetcryptocurrencylistingsTool(cfg),
		tools_cryptocurrency_data.CreateGetcryptocurrencybyidTool(cfg),
	}
}
