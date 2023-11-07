import React from 'react';
import Modal from 'react-modal';
import './ModalComponent.css';

Modal.setAppElement('#root'); // Set the root element for the modal

class ModalComponent extends React.Component {
  render() {
    return (
      <Modal
        isOpen={this.props.isOpen}
        onRequestClose={this.props.onRequestClose}
        contentLabel="Create Appointment"
        className="content"
      >
        {this.props.children}
      </Modal>
    );
  }
}

export default ModalComponent;
