DROP TABLE IF EXISTS sensor;
CREATE TABLE sensor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    node_id VARCHAR(64) NOT NULL,
    gas_type VARCHAR(32) NOT NULL,
    value DOUBLE NOT NULL,
    status VARCHAR(16) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX idx_node ON sensor(node_id);
CREATE INDEX idx_created ON sensor(created_at);
