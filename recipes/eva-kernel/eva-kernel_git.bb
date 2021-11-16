inherit module qprebuilt autotools-brokensep pkgconfig
DESCRIPTION = "EVA-kernel driver"
LICENSE          = "GPL-2.0 WITH Linux-syscall-note"
LIC_FILES_CHKSUM = "file://${WORKSPACE}/kernel-5.10/kernel_platform/msm-kernel/COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

DEPENDS = "bc-native rsync-native mmrm-kernel"
do_configure[depends] += "virtual/kernel:do_shared_workdir"
FILESPATH =+ "${WORKSPACE}/vendor/qcom/opensource/:"
SRC_URI = "file://eva-kernel/"
S = "${WORKDIR}/eva-kernel/"

do_compile() {
    cd ${WORKSPACE}/kernel-5.10/kernel_platform  && \
    BUILD_CONFIG=msm-kernel/build.config.neo \
    EXT_MODULES=../../vendor/qcom/opensource/eva-kernel/ \
    ROOTDIR=${WORKSPACE}/ \
    MODULE_OUT=${WORKDIR} \
    OUT_DIR=${WORKSPACE}/kernel-${PREFERRED_VERSION_linux-msm}/out/neo/ \
    KERNEL_UAPI_HEADERS_DIR=${STAGING_KERNEL_BUILDDIR} \
    INSTALL_MODULE_HEADERS=1 \
         ./build/build_module.sh
}

do_install() {
    install -d ${D}/usr/lib/modules/
    install -Dm0644 ${WORKDIR}/msm/msm-eva.ko -D ${D}${libdir}/modules/msm-eva.ko
}
FILES_${PN} += "${libdir}/modules*"
