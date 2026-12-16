# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Replace both values with your assignment 3 repository and commit hash.
# For a private repository use:
# SRC_URI = "git://git@github.com/cu-ecen-aeld/YOUR-REPO.git;protocol=ssh;nobranch=1"
SRC_URI = "git://git@github.com/AmeenFaraaz/assignment-3.git;protocol=ssh;nobranch=1"
SRCREV = "fb93e937283ee18a61ab5fefdb8afc0c0fe0083e"

PV = "1.0+git"

# Build only the server directory of the assignment repository
S = "${UNPACKDIR}/${BP}/server"

inherit update-rc.d
INITSCRIPT_NAME = "aesdsocket-start-stop"
INITSCRIPT_PARAMS = "defaults 99"

TARGET_LDFLAGS += "-pthread"

do_configure () {
	:
}

do_compile () {
	oe_runmake
}

do_install () {
	install -d ${D}${bindir}
	install -m 0755 ${S}/aesdsocket ${D}${bindir}/

	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${S}/aesdsocket-start-stop ${D}${sysconfdir}/init.d/
}
