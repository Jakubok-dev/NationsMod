package me.jakubok.nationsmod.networking.client;

import me.jakubok.nationsmod.NationsClient;
import me.jakubok.nationsmod.collection.TerritoryShape;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;

public class CacheATerritoryShape implements ClientPlayNetworking.PlayChannelHandler {
    @Override
    public void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
        NbtCompound nbt =  buf.readNbt();
        client.execute(() -> {
            TerritoryShape shape = new TerritoryShape(nbt);
            NationsClient.map.triangulations.put(shape.getId(), shape.cloneThePolygon().triangulate());
            NationsClient.map.client_shapes.put(shape.getId(), shape);
        });
    }
}
