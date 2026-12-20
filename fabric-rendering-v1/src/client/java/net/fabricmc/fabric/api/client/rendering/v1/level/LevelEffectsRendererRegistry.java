/*
 * Copyright (c) 2016, 2017, 2018, 2019 FabricMC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package net.fabricmc.fabric.api.client.rendering.v1.level;

import org.jspecify.annotations.Nullable;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import net.fabricmc.fabric.impl.client.rendering.level.LevelEffectsRendererRegistryImpl;

public final class LevelEffectsRendererRegistry {
	public static void registerSkyRenderer(ResourceKey<Level> levelKey, CustomSkyRenderer renderer) {
		LevelEffectsRendererRegistryImpl.registerSkyRenderer(levelKey, renderer);
	}

	public static void registerCloudRenderer(ResourceKey<Level> levelKey, CustomCloudRenderer renderer) {
		LevelEffectsRendererRegistryImpl.registerCloudRenderer(levelKey, renderer);
	}

	public static void registerWeatherRenderer(ResourceKey<Level> levelKey, CustomWeatherRenderer renderer) {
		LevelEffectsRendererRegistryImpl.registerWeatherRenderer(levelKey, renderer);
	}

	public static @Nullable CustomSkyRenderer getSkyRenderer(ResourceKey<Level> levelKey) {
		return LevelEffectsRendererRegistryImpl.getSkyRenderer(levelKey);
	}

	public static @Nullable CustomCloudRenderer getCloudRenderer(ResourceKey<Level> levelKey) {
		return LevelEffectsRendererRegistryImpl.getCloudRenderer(levelKey);
	}

	public static @Nullable CustomWeatherRenderer getWeatherRenderer(ResourceKey<Level> levelKey) {
		return LevelEffectsRendererRegistryImpl.getWeatherRenderer(levelKey);
	}

	private LevelEffectsRendererRegistry() {
	}
}
