package io.stainedust.api.host;

/**
 * host de leitura/escrita de nivel; muitos hooks recebem &dyn LevelHost ou &mut dyn LevelHost
 */
public interface LevelHost {
    String TRAIT_NAME = "LevelHost";
}
