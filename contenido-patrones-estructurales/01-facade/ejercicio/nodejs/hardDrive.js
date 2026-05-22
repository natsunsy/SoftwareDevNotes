class HardDrive {
    readBootSector() {
        console.log('Leyendo sector de arranque...');
        return Buffer.alloc(512);
    }
}

module.exports = HardDrive;
