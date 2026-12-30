package io.stainedust.api.host;

/**
 * host dos hooks de cliente; inclui Host + areas *ClientHost
 */
public interface ClientHost extends AudioClientHost, ClientInputClientHost, ClientNarratorClientHost, ClientOptionsClientHost, ClientRenderClientHost, ClientTextClientHost, ClientViewClientHost, ConfigClientHost, DrawClientHost, EffectsClientHost, ItemParticlesClientHost, ItemsClientHost, MenusClientHost, NetworkClientHost, PayloadsClientHost, PlayersClientHost, RecipesClientHost, ScoreboardClientHost, ScreensClientHost, ServicesClientHost {
    String TRAIT_NAME = "ClientHost";
}
