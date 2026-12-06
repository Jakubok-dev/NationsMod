package me.jakubok.nationsmod.networking.server;

import me.jakubok.nationsmod.networking.Packets;
import me.jakubok.nationsmod.registries.LegalOrganisationRegistry;
import me.jakubok.nationsmod.registries.territory.TerritoryShapeRegistry;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;

public class PrepareTheMap implements ServerPlayNetworking.PlayChannelHandler {
    @Override
    public void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
        server.execute(() -> {
            TerritoryShapeRegistry.getRegistry(server).getTheShapes().forEach((id, ent) -> {
                NbtCompound nbt = ent.writeToNbtAndReturn(new NbtCompound());
                PacketByteBuf buffer = PacketByteBufs.create();
                buffer.writeNbt(nbt);
                ServerPlayNetworking.send(player, Packets.CACHE_A_TERRITORY_SHAPE, buffer);
            });

            LegalOrganisationRegistry.getRegistry(server).getOrganisations().forEach((id, ent) -> {
                NbtCompound nbt = ent.writeToNbtAndReturn(new NbtCompound());
                PacketByteBuf buffer = PacketByteBufs.create();
                buffer.writeNbt(nbt);
                ServerPlayNetworking.send(player, Packets.CACHE_A_LEGAL_ORGANISATION, buffer);
            });
        });
    }
}
