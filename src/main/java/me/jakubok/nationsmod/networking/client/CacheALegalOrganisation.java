package me.jakubok.nationsmod.networking.client;

import me.jakubok.nationsmod.NationsClient;
import me.jakubok.nationsmod.administration.district.District;
import me.jakubok.nationsmod.administration.nation.Nation;
import me.jakubok.nationsmod.administration.province.Province;
import me.jakubok.nationsmod.administration.town.Town;
import me.jakubok.nationsmod.registries.LegalOrganisationRegistry;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;

public class CacheALegalOrganisation implements ClientPlayNetworking.PlayChannelHandler {
    @Override
    public void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
        NbtCompound nbt = buf.readNbt();
        client.execute(() -> {
            if (nbt.getBoolean("isADistrict")) {
                District org = new District(nbt, null);
                NationsClient.map.client_orgs.register(org);
            }
            if (nbt.getBoolean("isATown")) {
                Town org = new Town(nbt, null);
                NationsClient.map.client_orgs.register(org);
            }
            if (nbt.getBoolean("isAProvince")) {
                Province org = new Province(nbt, null);
                NationsClient.map.client_orgs.register(org);
            }
            if (nbt.getBoolean("isANation")) {
                Nation org = new Nation(nbt, null);
                NationsClient.map.client_orgs.register(org);
            }
        });
    }
}
