#
# MerryWOS product for Xiaomi 17 (pudding).
# Inherits the device-tested LineageOS product to retain hardware and vendor integration.
#
$(call inherit-product, device/xiaomi/pudding/lineage_pudding.mk)

PRODUCT_NAME := merrywos_pudding
PRODUCT_DEVICE := pudding
PRODUCT_BRAND := Merryweather
PRODUCT_MODEL := MerryWOS
PRODUCT_MANUFACTURER := Merryweather

# Keep the upstream device fingerprint and vendor properties inherited.
# Some stock vendor components validate these values.
