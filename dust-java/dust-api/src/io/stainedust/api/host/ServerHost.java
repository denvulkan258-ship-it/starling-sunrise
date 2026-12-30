package io.stainedust.api.host;

/**
 * host dos hooks de servidor; inclui Host + todas as areas *ServerHost
 */
public interface ServerHost extends AdvancementsServerHost, BossBarsServerHost, ConfigServerHost, ConfigurationTasksServerHost, DisplaysServerHost, EntitiesServerHost, FluidsServerHost, MerchantsServerHost, MinecartsServerHost, MobsServerHost, ModStateServerHost, PayloadsServerHost, PlayersServerHost, ProjectilesServerHost, ScoreboardServerHost, ServicesServerHost {
    String TRAIT_NAME = "ServerHost";
}
