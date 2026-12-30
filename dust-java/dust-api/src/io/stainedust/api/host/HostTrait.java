package io.stainedust.api.host;

/**
 * servicos comuns aos dois lados
 */
public interface HostTrait extends BlockEntitiesHost, BlockStatesHost, ConfigHost, DatafixHost, EntitiesHost, FluidsHost, ItemEntitiesHost, ItemsHost, KeysHost, LevelsHost, LivingHost, MathHost, MobsHost, ModStateHost, PayloadDropsHost, PayloadTokensHost, PlayersHost, RecipePropertiesHost, RecipesHost, ResourcesHost, TagsHost, TextHost {
    String TRAIT_NAME = "Host";
}
